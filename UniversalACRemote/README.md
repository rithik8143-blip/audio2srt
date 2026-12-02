# Universal AC Remote (Android)

Native Kotlin app that turns a phone's **IR blaster** into a remote for air conditioners.
Samsung first, plus LG, Daikin, Voltas, Blue Star, Lloyd, Hitachi, Panasonic, Whirlpool, Carrier, Haier,
Toshiba, Mitsubishi Electric, Godrej, Onida and Hisense.

* minSdk 26 (Android 8.0), targetSdk 34, Kotlin, no third-party libraries (plain Android framework, no AndroidX)
* Real infrared through `android.hardware.ConsumerIrManager`, at each protocol's own carrier frequency (36.7 / 38 kHz)
* 50 manufacturer code sets (protocol × remote model), 4,800 states each
* Samsung Wi-Fi ACs over SmartThings for phones without an IR blaster

---

## 1. Install the APK

| File | Use |
|---|---|
| `UniversalACRemote-release.apk` | Normal install. Signed with the release key in `keystore/` (APK Signature Scheme v2 + v3). |
| `UniversalACRemote-debug.apk` | Same app, `debuggable=true`, signed with a debug key. Use it for logcat or debugging. |

**On the phone**
1. Copy the APK to the phone (WhatsApp to yourself, Google Drive, a USB cable, …) and tap it.
2. If Android blocks it, allow **Install unknown apps** for the app you opened it from (Chrome, Files, Drive…).
3. Tap **Install** and open **AC Remote**.
4. If Play Protect warns about an unknown developer, choose **More details → Install anyway**. It's sideloaded, not from Play.

**With a PC (adb)**
```bash
adb install -r UniversalACRemote-release.apk
```
You can't install the debug and release APKs over each other because they use different signing keys. Uninstall one first.

## 2. First use
1. **Add your AC** → choose the brand.
2. Point the top of the phone at the AC from 2–5 m and tap **Test: ON · Cool 24°**.
3. If the AC beeps or reacts, tap **Yes, it worked**. If not, tap **No – next** to try the next code set.
4. Name the AC. The profile is marked **✓ tested** only after you confirm it worked.
5. Not working with any listed set? Tap **Try all 50 code sets**, or import your own codes (section 6).

## 3. Features
Power, 16–30 °C (limited to what the protocol supports), Auto/Cool/Heat/Dry/Fan modes, Auto/Low/Med/High fan,
Swing, Turbo, Sleep, ON/OFF timer, favourites, multiple AC profiles, a circular drag dial with a temperature display,
and a dark gradient UI that adapts to phones and tablets.

Swing, Turbo and Sleep are greyed out if a code set can't encode them. The app works this out from the code data itself.

**Timers run on the phone.** At the chosen time the phone sends the ON/OFF command. Each AC model encodes its own
timer differently, so a phone-side timer is the only approach that behaves the same for every brand. For IR, the phone must
still be in sight of the AC at that time.

**AC remotes are one-way.** The app shows the state it last *sent*. If someone uses the original remote, the
display can drift until the next button press re-sends the full state. That's normal for IR AC remotes.

## 4. Phones without an IR blaster
Infrared needs a physical IR LED. The app detects this with `ConsumerIrManager.hasIrEmitter()`, then says so and
won't pretend to send. Your options:
* **Samsung Wi-Fi ACs → SmartThings.** Go to Settings → SmartThings, paste a Personal Access Token from
  <https://account.smartthings.com/tokens>, then Add AC → Samsung → *Connect with SmartThings*. Note: SmartThings tokens
  now **expire after 24 hours**, so you'll need to paste a new one when the app reports 401. A permanent setup needs a
  SmartThings OAuth app, which isn't included.
* Use a phone with an IR emitter (many Xiaomi/Redmi/POCO phones, some Vivo/Honor/Huawei models).

## 5. How the IR codes were made, and what "verified" means
The IR timings aren't hand-written. `tools/codegen` compiles the open-source
[IRremoteESP8266](https://github.com/crankyoldgit/IRremoteESP8266) library (v2.9.0, pinned commit, LGPL-2.1) and
calls its `IRac::sendAc()` for every app state. It records the exact mark/space pulses and stores them losslessly in
`app/src/main/assets/codes/*.acir.gz` (656 KB in total).

Checks run when this build was made:
* **3,840,000 / 3,840,000 keys** (50 code sets × 4,800 states × 16 change masks): the Kotlin decoder's output matches
  the reference library's pulses exactly (`tools/codegen/last_verify_report.txt`).
* **Every unique frame** decodes back to the intended protocol with the library's own IR decoder (`last_gen_report.txt`).
* Two generator runs produce byte-identical packs. This check caught an upstream bug: `HITACHI_AC296` left some state
  bits uninitialised. The generator now zeroes them, which matches real captures.
* 15 JUnit tests (`app/src/test`), including a golden sample of the reference hashes.

**What this does NOT prove.** I haven't tested any code set on a physical AC, and I didn't run the app on a phone or
emulator, because this build environment has neither. The *reference* column in `catalog.json` lists the brands and
models the IRremoteESP8266 community documents for each protocol. Brands with no documented protocol there
(**Blue Star, Lloyd, Godrej, Onida**) get *generic OEM code sets* (Gree/Midea/Coolix/TCL/…) to try. **Hisense** gets the
Kelon (Hisense-group) protocol plus generic sets. A model only counts as supported once it passes the in-app test on
your AC.

## 6. Importing your own codes (any brand)
Settings → **Import code file** accepts:
* **Flipper Zero `.ir` files** (raw signals). Button names like `Off`, `Cool_hi`, `Cool_lo`, `Heat_hi`, `Dh` are mapped automatically.
* **`acremote-codes-v1` JSON**:
```json
{
  "format": "acremote-codes-v1",
  "id": "my_lloyd",
  "name": "My Lloyd 1.5T",
  "brand": "Lloyd",
  "frequency": 38000,
  "codes": {
    "off": "0000 006D 0022 0002 0157 00AC ...",
    "cool_24_auto": "9000 4500 560 1690 560 560 ...",
    "cool_24": "...",
    "cool": "...",
    "heat": "...",
    "swing": "...", "turbo": "...", "sleep": "..."
  }
}
```
Values can be learned Pronto hex (`0000 …`) or µs timings. For each state the app tries, in order:
`<mode>_<temp>_<fan>`, `<mode>_<temp>`, `<mode>_<fan>`, `<mode>`, `on`. Then use **Add AC → Use my imported codes**.

## 7. Building from source
**Android Studio** (recommended): *File → Open* this folder, let Gradle sync, then *Build → Build APK(s)*.
For a signed release: `./gradlew assembleRelease` (signing reads `keystore/release.properties`).
Gradle setup: AGP 8.7.3, Kotlin 2.0.21, Gradle wrapper 8.14.3, compileSdk 34. If Studio offers to upgrade AGP, accept.

**Offline script (how the shipped APKs were built):** `./build_apk.sh` (aapt2 → kotlinc → dx → zipalign → apksigner,
against the API-23 platform jar). I built the APKs this way because Google's Maven repository wasn't reachable here,
so **the Gradle build itself hasn't been run**. It uses the same sources, manifest and assets.

Unit tests: `./gradlew test`.

## 8. Project layout
```
app/src/main/java/com/universalac/remote/
  core/   AcState (state + index), CodePack (ACIR decoder), RawCodes (Pronto/Flipper)
  ir/     IrTransmitter (ConsumerIrManager, frequency fallback, 2 s chunking)
  data/   Catalog (brands JSON), CodeRepository, Profiles (store), RemoteController, timers
  net/    SmartThings REST client
  ui/     MainActivity (remote), BrandActivity, SetupActivity (test wizard), DevicesActivity,
          SettingsActivity, TempDialView/PowerButton/Tile widgets, glyph icons
app/src/main/assets/catalog.json   brand → code-set mapping (edit to add brands)
app/src/main/assets/codes/         50 generated code packs
tools/codegen/                     database generator (C++ + IRremoteESP8266)
tools/verifier/                    full bit-exact verifier
keystore/                          release + debug keys (see SECURITY note)
```

## 9. Security note on the keystore
`keystore/release.jks` and its passwords in `release.properties` are included so you can rebuild and update this exact
app. **Back them up.** Android only accepts updates signed with the same key. If you publish the app, keep the keystore
private and don't commit it to a public repo.

## 10. Licence
App code: yours. IR timing data is generated with IRremoteESP8266 (LGPL-2.1). Keep that notice if you distribute the app.
