#include <jni.h>
#include <android/log.h>
#include <stdlib.h>
#include <string.h>
#include <stdbool.h>
#include "whisper.h"
#include "ggml.h"

#define TAG "Audio2SRT"
#define LOGI(...) __android_log_print(ANDROID_LOG_INFO, TAG, __VA_ARGS__)

static volatile int g_cancel = 0;

struct cb_ctx {
    JNIEnv *env;
    jobject listener;
    jmethodID mid_progress;
    jmethodID mid_segment;
};

static jbyteArray to_bytes(JNIEnv *env, const char *s) {
    if (!s) s = "";
    jsize n = (jsize) strlen(s);
    jbyteArray arr = (*env)->NewByteArray(env, n);
    (*env)->SetByteArrayRegion(env, arr, 0, n, (const jbyte *) s);
    return arr;
}

static void on_progress(struct whisper_context *ctx, struct whisper_state *state, int progress, void *ud) {
    (void) ctx; (void) state;
    struct cb_ctx *c = (struct cb_ctx *) ud;
    (*c->env)->CallVoidMethod(c->env, c->listener, c->mid_progress, (jint) progress);
}

static void on_segment(struct whisper_context *ctx, struct whisper_state *state, int n_new, void *ud) {
    (void) state;
    struct cb_ctx *c = (struct cb_ctx *) ud;
    const int n = whisper_full_n_segments(ctx);
    for (int i = n - n_new; i < n; i++) {
        if (i < 0) continue;
        jbyteArray txt = to_bytes(c->env, whisper_full_get_segment_text(ctx, i));
        (*c->env)->CallVoidMethod(c->env, c->listener, c->mid_segment,
                                  (jlong) whisper_full_get_segment_t0(ctx, i),
                                  (jlong) whisper_full_get_segment_t1(ctx, i),
                                  txt);
        (*c->env)->DeleteLocalRef(c->env, txt);
    }
}

static bool on_encoder_begin(struct whisper_context *ctx, struct whisper_state *state, void *ud) {
    (void) ctx; (void) state; (void) ud;
    return g_cancel == 0;
}

static bool on_abort(void *ud) {
    (void) ud;
    return g_cancel != 0;
}

JNIEXPORT jlong JNICALL
Java_com_rithik_audio2srt_WhisperLib_initContext(JNIEnv *env, jclass clazz, jstring path) {
    (void) clazz;
    const char *p = (*env)->GetStringUTFChars(env, path, NULL);
    struct whisper_context_params cp = whisper_context_default_params();
    cp.use_gpu = false;
    struct whisper_context *ctx = whisper_init_from_file_with_params(p, cp);
    (*env)->ReleaseStringUTFChars(env, path, p);
    return (jlong) ctx;
}

JNIEXPORT void JNICALL
Java_com_rithik_audio2srt_WhisperLib_freeContext(JNIEnv *env, jclass clazz, jlong ptr) {
    (void) env; (void) clazz;
    if (ptr) whisper_free((struct whisper_context *) ptr);
}

JNIEXPORT void JNICALL
Java_com_rithik_audio2srt_WhisperLib_cancel(JNIEnv *env, jclass clazz) {
    (void) env; (void) clazz;
    g_cancel = 1;
}

JNIEXPORT jint JNICALL
Java_com_rithik_audio2srt_WhisperLib_transcribe(JNIEnv *env, jclass clazz, jlong ptr, jint threads,
                                                jfloatArray audio, jstring lang, jboolean translate,
                                                jboolean beam, jint maxLen, jobject listener) {
    (void) clazz;
    struct whisper_context *ctx = (struct whisper_context *) ptr;
    g_cancel = 0;

    jclass lc = (*env)->GetObjectClass(env, listener);
    struct cb_ctx c;
    c.env = env;
    c.listener = listener;
    c.mid_progress = (*env)->GetMethodID(env, lc, "onProgress", "(I)V");
    c.mid_segment = (*env)->GetMethodID(env, lc, "onSegment", "(JJ[B)V");

    const char *lang_c = (*env)->GetStringUTFChars(env, lang, NULL);

    struct whisper_full_params p = whisper_full_default_params(
            beam ? WHISPER_SAMPLING_BEAM_SEARCH : WHISPER_SAMPLING_GREEDY);
    if (beam) {
        p.beam_search.beam_size = 5;
    }
    p.greedy.best_of = 5;
    p.print_realtime = false;
    p.print_progress = false;
    p.print_timestamps = false;
    p.print_special = false;
    p.translate = translate ? true : false;
    p.language = lang_c;
    p.detect_language = false;
    p.n_threads = threads;
    p.offset_ms = 0;
    p.no_context = false;
    p.single_segment = false;
    p.suppress_nst = true;
    if (maxLen > 0) {
        p.token_timestamps = true;
        p.max_len = maxLen;
        p.split_on_word = true;
    }
    p.progress_callback = on_progress;
    p.progress_callback_user_data = &c;
    p.new_segment_callback = on_segment;
    p.new_segment_callback_user_data = &c;
    p.encoder_begin_callback = on_encoder_begin;
    p.encoder_begin_callback_user_data = NULL;
    p.abort_callback = on_abort;
    p.abort_callback_user_data = NULL;

    jfloat *data = (*env)->GetFloatArrayElements(env, audio, NULL);
    jsize len = (*env)->GetArrayLength(env, audio);

    whisper_reset_timings(ctx);
    LOGI("whisper_full: %d samples, %d threads, lang=%s", (int) len, (int) threads, lang_c);
    int rc = whisper_full(ctx, p, data, len);
    whisper_print_timings(ctx);

    (*env)->ReleaseFloatArrayElements(env, audio, data, JNI_ABORT);
    (*env)->ReleaseStringUTFChars(env, lang, lang_c);
    if (g_cancel) return -100;
    return rc;
}

JNIEXPORT jstring JNICALL
Java_com_rithik_audio2srt_WhisperLib_systemInfo(JNIEnv *env, jclass clazz) {
    (void) clazz;
    return (*env)->NewStringUTF(env, whisper_print_system_info());
}
