// JNI bridge for CutWise AI: whisper.cpp speech recognition (word-level timestamps) and
// Silero VAD (bundled in whisper.cpp v1.7.6). Everything runs on-device on the CPU.
#include <jni.h>
#include <android/log.h>
#include <stdlib.h>
#include <string.h>
#include <stdbool.h>
#include "whisper.h"

#define TAG "CutWiseNative"
#define LOGI(...) __android_log_print(ANDROID_LOG_INFO, TAG, __VA_ARGS__)

static volatile int g_cancel = 0;

struct cb_ctx {
    JNIEnv *env;
    jobject listener;
    jmethodID mid_progress;
};

static void on_progress(struct whisper_context *ctx, struct whisper_state *state, int progress, void *ud) {
    (void) ctx; (void) state;
    struct cb_ctx *c = (struct cb_ctx *) ud;
    (*c->env)->CallVoidMethod(c->env, c->listener, c->mid_progress, (jint) progress);
}

static bool on_encoder_begin(struct whisper_context *ctx, struct whisper_state *state, void *ud) {
    (void) ctx; (void) state; (void) ud;
    return g_cancel == 0;
}

static bool on_abort(void *ud) {
    (void) ud;
    return g_cancel != 0;
}

static jbyteArray to_bytes(JNIEnv *env, const char *s) {
    if (!s) s = "";
    jsize n = (jsize) strlen(s);
    jbyteArray arr = (*env)->NewByteArray(env, n);
    (*env)->SetByteArrayRegion(env, arr, 0, n, (const jbyte *) s);
    return arr;
}

JNIEXPORT jlong JNICALL
Java_com_rithik_cutwise_nativebridge_WhisperNative_initContext(JNIEnv *env, jclass clazz, jstring path) {
    (void) clazz;
    const char *p = (*env)->GetStringUTFChars(env, path, NULL);
    struct whisper_context_params cp = whisper_context_default_params();
    cp.use_gpu = false;
    struct whisper_context *ctx = whisper_init_from_file_with_params(p, cp);
    (*env)->ReleaseStringUTFChars(env, path, p);
    return (jlong) ctx;
}

JNIEXPORT void JNICALL
Java_com_rithik_cutwise_nativebridge_WhisperNative_freeContext(JNIEnv *env, jclass clazz, jlong ptr) {
    (void) env; (void) clazz;
    if (ptr) whisper_free((struct whisper_context *) ptr);
}

JNIEXPORT void JNICALL
Java_com_rithik_cutwise_nativebridge_WhisperNative_cancel(JNIEnv *env, jclass clazz) {
    (void) env; (void) clazz;
    g_cancel = 1;
}

JNIEXPORT void JNICALL
Java_com_rithik_cutwise_nativebridge_WhisperNative_resetCancel(JNIEnv *env, jclass clazz) {
    (void) env; (void) clazz;
    g_cancel = 0;
}

/*
 * Transcribes one chunk. Words are delivered through listener.onWord(t0, t1, pMean, pMin, utf8)
 * with t0/t1 in 10 ms units relative to the chunk start. max_len = 1 + split_on_word makes
 * whisper.cpp emit one segment per word, each with its own token-level timestamps.
 */
JNIEXPORT jint JNICALL
Java_com_rithik_cutwise_nativebridge_WhisperNative_transcribe(JNIEnv *env, jclass clazz, jlong ptr, jint threads,
                                                          jfloatArray audio, jstring lang, jboolean beam,
                                                          jstring prompt, jobject listener) {
    (void) clazz;
    struct whisper_context *ctx = (struct whisper_context *) ptr;

    jclass lc = (*env)->GetObjectClass(env, listener);
    struct cb_ctx c;
    c.env = env;
    c.listener = listener;
    c.mid_progress = (*env)->GetMethodID(env, lc, "onProgress", "(I)V");
    jmethodID mid_word = (*env)->GetMethodID(env, lc, "onWord", "(JJFF[B)V");

    const char *lang_c = (*env)->GetStringUTFChars(env, lang, NULL);
    const char *prompt_c = (*env)->GetStringUTFChars(env, prompt, NULL);

    struct whisper_full_params p = whisper_full_default_params(
            beam ? WHISPER_SAMPLING_BEAM_SEARCH : WHISPER_SAMPLING_GREEDY);
    if (beam) p.beam_search.beam_size = 5;
    p.print_realtime = false;
    p.print_progress = false;
    p.print_timestamps = false;
    p.print_special = false;
    p.translate = false;
    p.language = lang_c;
    p.detect_language = false;
    p.n_threads = threads;
    // Each chunk (≤ ~28 s, one Whisper window) stands alone: conditioning on earlier text makes
    // Whisper skip repeated sentences, and repeated sentences are exactly what retake detection
    // needs to see.
    p.no_context = true;
    p.single_segment = false;
    p.suppress_nst = true;
    p.token_timestamps = true;
    p.max_len = 1;
    p.split_on_word = true;
    if (prompt_c && prompt_c[0]) p.initial_prompt = prompt_c;
    p.progress_callback = on_progress;
    p.progress_callback_user_data = &c;
    p.encoder_begin_callback = on_encoder_begin;
    p.encoder_begin_callback_user_data = NULL;
    p.abort_callback = on_abort;
    p.abort_callback_user_data = NULL;

    jfloat *data = (*env)->GetFloatArrayElements(env, audio, NULL);
    jsize len = (*env)->GetArrayLength(env, audio);

    int rc = whisper_full(ctx, p, data, len);
    (*env)->ReleaseFloatArrayElements(env, audio, data, JNI_ABORT);

    if (rc == 0 && !g_cancel) {
        const whisper_token eot = whisper_token_eot(ctx);
        const int n = whisper_full_n_segments(ctx);
        for (int i = 0; i < n; i++) {
            const int nt = whisper_full_n_tokens(ctx, i);
            float sum = 0.f, mn = 1.f;
            int cnt = 0;
            for (int t = 0; t < nt; t++) {
                whisper_token_data d = whisper_full_get_token_data(ctx, i, t);
                if (d.id >= eot) continue;
                sum += d.p;
                if (d.p < mn) mn = d.p;
                cnt++;
            }
            if (cnt == 0) continue;
            jbyteArray txt = to_bytes(env, whisper_full_get_segment_text(ctx, i));
            (*env)->CallVoidMethod(env, listener, mid_word,
                                   (jlong) whisper_full_get_segment_t0(ctx, i),
                                   (jlong) whisper_full_get_segment_t1(ctx, i),
                                   (jfloat) (sum / cnt), (jfloat) mn, txt);
            (*env)->DeleteLocalRef(env, txt);
        }
    }

    (*env)->ReleaseStringUTFChars(env, lang, lang_c);
    (*env)->ReleaseStringUTFChars(env, prompt, prompt_c);
    if (g_cancel) return -100;
    return rc;
}

JNIEXPORT jstring JNICALL
Java_com_rithik_cutwise_nativebridge_WhisperNative_detectedLanguage(JNIEnv *env, jclass clazz, jlong ptr) {
    (void) clazz;
    int id = whisper_full_lang_id((struct whisper_context *) ptr);
    const char *s = id >= 0 ? whisper_lang_str(id) : "";
    return (*env)->NewStringUTF(env, s ? s : "");
}

JNIEXPORT jboolean JNICALL
Java_com_rithik_cutwise_nativebridge_WhisperNative_isMultilingual(JNIEnv *env, jclass clazz, jlong ptr) {
    (void) env; (void) clazz;
    return whisper_is_multilingual((struct whisper_context *) ptr) ? JNI_TRUE : JNI_FALSE;
}

JNIEXPORT jlong JNICALL
Java_com_rithik_cutwise_nativebridge_WhisperNative_vadInit(JNIEnv *env, jclass clazz, jstring path, jint threads) {
    (void) clazz;
    const char *p = (*env)->GetStringUTFChars(env, path, NULL);
    struct whisper_vad_context_params vp = whisper_vad_default_context_params();
    vp.n_threads = threads;
    vp.use_gpu = false;
    struct whisper_vad_context *v = whisper_vad_init_from_file_with_params(p, vp);
    (*env)->ReleaseStringUTFChars(env, path, p);
    return (jlong) v;
}

JNIEXPORT void JNICALL
Java_com_rithik_cutwise_nativebridge_WhisperNative_vadFree(JNIEnv *env, jclass clazz, jlong ptr) {
    (void) env; (void) clazz;
    if (ptr) whisper_vad_free((struct whisper_vad_context *) ptr);
}

/** Returns one speech probability per VAD window (512 samples = 32 ms at 16 kHz), or null on failure. */
JNIEXPORT jfloatArray JNICALL
Java_com_rithik_cutwise_nativebridge_WhisperNative_vadDetect(JNIEnv *env, jclass clazz, jlong ptr, jfloatArray audio) {
    (void) clazz;
    struct whisper_vad_context *v = (struct whisper_vad_context *) ptr;
    jfloat *data = (*env)->GetFloatArrayElements(env, audio, NULL);
    jsize len = (*env)->GetArrayLength(env, audio);
    bool ok = whisper_vad_detect_speech(v, data, len);
    (*env)->ReleaseFloatArrayElements(env, audio, data, JNI_ABORT);
    if (!ok) return NULL;
    int n = whisper_vad_n_probs(v);
    float *probs = whisper_vad_probs(v);
    jfloatArray out = (*env)->NewFloatArray(env, n);
    (*env)->SetFloatArrayRegion(env, out, 0, n, probs);
    return out;
}

JNIEXPORT jstring JNICALL
Java_com_rithik_cutwise_nativebridge_WhisperNative_systemInfo(JNIEnv *env, jclass clazz) {
    (void) clazz;
    return (*env)->NewStringUTF(env, whisper_print_system_info());
}
