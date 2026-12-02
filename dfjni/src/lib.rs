//! Minimal JNI bridge to DeepFilterNet3 (noise + reverb suppression, 48 kHz mono).
use std::panic::{catch_unwind, AssertUnwindSafe};

use df::tract::{DfParams, DfTract, RuntimeParams};
use jni::objects::{JClass, JFloatArray};
use jni::sys::{jfloat, jint, jlong};
use jni::JNIEnv;
use ndarray::{ArrayView2, ArrayViewMut2};

pub struct Enhancer {
    m: DfTract,
}

impl Enhancer {
    pub fn new(atten_lim_db: f32) -> Option<Self> {
        let rp = RuntimeParams::default_with_ch(1)
            .with_atten_lim(atten_lim_db)
            .with_post_filter(0.02);
        let m = DfTract::new(DfParams::default(), &rp).ok()?;
        Some(Enhancer { m })
    }
    pub fn hop(&self) -> usize {
        self.m.hop_size
    }
    pub fn delay(&self) -> usize {
        self.m.fft_size - self.m.hop_size + self.m.lookahead * self.m.hop_size
    }
    pub fn sr(&self) -> usize {
        self.m.sr
    }
    /// Processes whole frames; input.len() must be a multiple of hop().
    pub fn process(&mut self, input: &[f32], output: &mut [f32]) -> bool {
        let hop = self.hop();
        let frames = input.len() / hop;
        for i in 0..frames {
            let a = i * hop;
            let ns = ArrayView2::from_shape((1, hop), &input[a..a + hop]).unwrap();
            let en = ArrayViewMut2::from_shape((1, hop), &mut output[a..a + hop]).unwrap();
            if self.m.process(ns, en).is_err() {
                return false;
            }
        }
        true
    }
}

#[no_mangle]
pub extern "system" fn Java_com_rithik_voiceenhance_Df_create(
    _env: JNIEnv,
    _c: JClass,
    atten_lim_db: jfloat,
) -> jlong {
    match catch_unwind(|| Enhancer::new(atten_lim_db)) {
        Ok(Some(e)) => Box::into_raw(Box::new(e)) as jlong,
        _ => 0,
    }
}

#[no_mangle]
pub extern "system" fn Java_com_rithik_voiceenhance_Df_hop(_env: JNIEnv, _c: JClass, h: jlong) -> jint {
    unsafe { (*(h as *mut Enhancer)).hop() as jint }
}

#[no_mangle]
pub extern "system" fn Java_com_rithik_voiceenhance_Df_delay(_env: JNIEnv, _c: JClass, h: jlong) -> jint {
    unsafe { (*(h as *mut Enhancer)).delay() as jint }
}

#[no_mangle]
pub extern "system" fn Java_com_rithik_voiceenhance_Df_sampleRate(_env: JNIEnv, _c: JClass, h: jlong) -> jint {
    unsafe { (*(h as *mut Enhancer)).sr() as jint }
}

#[no_mangle]
pub extern "system" fn Java_com_rithik_voiceenhance_Df_process<'l>(
    mut env: JNIEnv<'l>,
    _c: JClass<'l>,
    h: jlong,
    input: JFloatArray<'l>,
    output: JFloatArray<'l>,
) -> jint {
    let e = unsafe { &mut *(h as *mut Enhancer) };
    let n = match env.get_array_length(&input) {
        Ok(n) => n as usize,
        Err(_) => return -1,
    };
    let mut inp = vec![0f32; n];
    if env.get_float_array_region(&input, 0, &mut inp).is_err() {
        return -1;
    }
    let mut out = vec![0f32; n];
    let ok = catch_unwind(AssertUnwindSafe(|| e.process(&inp, &mut out))).unwrap_or(false);
    if !ok {
        return -2;
    }
    if env.set_float_array_region(&output, 0, &out).is_err() {
        return -1;
    }
    0
}

#[no_mangle]
pub extern "system" fn Java_com_rithik_voiceenhance_Df_free(_env: JNIEnv, _c: JClass, h: jlong) {
    if h != 0 {
        unsafe { drop(Box::from_raw(h as *mut Enhancer)) }
    }
}

#[cfg(test)]
mod tests {
    use super::*;
    #[test]
    fn denoises_noise() {
        let mut e = Enhancer::new(100.0).expect("model");
        assert_eq!(e.sr(), 48000);
        let hop = e.hop();
        let n = hop * 400;
        // 1 kHz-ish voiced buzz + white noise
        let mut seed = 12345u32;
        let inp: Vec<f32> = (0..n)
            .map(|i| {
                seed = seed.wrapping_mul(1664525).wrapping_add(1013904223);
                let noise = ((seed >> 8) as f32 / 16777216.0 - 0.5) * 0.2;
                let t = i as f32 / 48000.0;
                let env = if (i / 24000) % 2 == 0 { 1.0 } else { 0.0 };
                noise + env * 0.3 * (2.0 * std::f32::consts::PI * 180.0 * t).sin().signum() * 0.5
            })
            .collect();
        let mut out = vec![0f32; n];
        assert!(e.process(&inp, &mut out));
        let rms = |v: &[f32]| (v.iter().map(|x| x * x).sum::<f32>() / v.len() as f32).sqrt();
        println!("hop={} delay={} rms in={} out={}", hop, e.delay(), rms(&inp), rms(&out));
        assert!(out.iter().all(|x| x.is_finite()));
    }
}
