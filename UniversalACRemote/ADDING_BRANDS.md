# Adding AC brands and code sets

There are three ways to add a brand, from easiest to most complete.

## A. Map a brand to existing code sets (no code, about 2 minutes)
Many brands reuse another maker's IR protocol (OEM). Edit `app/src/main/assets/catalog.json`:
```json
{"id": "sansui", "name": "Sansui", "color": "#0A5", "documented": [], "related": ["midea", "coolix"]}
```
* `documented`: code sets proven for this brand (shown first, green badge)
* `related`: sister-brand or likely protocols (purple badge)
* every brand also gets the `oem_generic` list, plus a "Try all code sets" button

Rebuild the APK. That's all.

## B. Generate a new protocol or model from IRremoteESP8266 (exact, verifiable)
If the AC's protocol is supported by IRremoteESP8266 (`IRac::isProtocolSupported`), you can add it as a full
4,800-state code set:

1. Add a line to `kCases[]` in `tools/codegen/gen.cpp`:
   ```cpp
   {"fujitsu_arrah2e", FUJITSU_AC, fujitsu_ac_remote_model_t::ARRAH2E},
   ```
   The id must be lowercase `[a-z0-9_]`. The model is the library's model enum, or `-1`.
2. Run the generator (needs git, g++, python3, gzip):
   ```bash
   cd tools/codegen && ./generate.sh
   ```
   This clones the pinned library commit, compiles it in test mode, captures every pulse, writes
   `app/src/main/assets/codes/<id>.acir.gz`, and prints a report. Check `decodeOK=N/N`: every frame must decode
   back to the protocol.
3. Verify bit-exactness (needs kotlinc):
   ```bash
   kotlinc ../../app/src/main/java/com/universalac/remote/core/*.kt ../verifier/VerifyPacks.kt -include-runtime -d verifier.jar
   java -cp verifier.jar VerifyPacksKt ../../app/src/main/assets/codes work/verify ../../app/src/test/resources/golden_samples.txt
   ```
   You need `TOTAL … failures=0`. This also refreshes the golden samples used by `./gradlew test`.
4. Add it to `catalog.json` under `codesets` (name and reference models) and to a brand's `documented` or `related` list.
5. Rebuild, then **test on the real AC with the setup wizard** before calling the brand supported.

To update all codes to a newer IRremoteESP8266 release, change `LIB_COMMIT` in `generate.sh` and repeat steps 2–3.

### Pack format (ACIR v1)
`gzip("ACIR", u8 version, u32 freq, u8 changeBits, pairs[], signals[], table[])`. See the comment in `CodePack.kt`.
The state index is `((((((power*5+mode)*15+temp-16)*4+fan)*2+swing)*2+turbo)*2+sleep)`. The change mask
(power/swing/turbo/sleep changed since the last send) selects the right frame for toggle-style protocols
such as Whirlpool power, Coolix swing or Midea turbo.

## C. Learned codes for unsupported ACs (no rebuild)
If the protocol isn't in IRremoteESP8266, capture the original remote's buttons with any IR learner, for example
a Flipper Zero, an Arduino/ESP running IRrecvDumpV2, or a Broadlink exported as Pronto. Then import the `.ir` or
`acremote-codes-v1` JSON file in **Settings → Import code file** (format in README §6). Learned codes are replayed
exactly. Because AC codes contain the whole state, learn one code per mode/temp/fan combination you use
(e.g. `cool_24_auto`), plus `off`.

## Why "documented" isn't the same as "works on your unit"
The reference list in `catalog.json` comes from the IRremoteESP8266 sources: models that contributors captured and
tested. Manufacturers change protocols between model years and regions (especially Indian OEM brands). That's why the
app marks a profile **✓ tested** only after you confirm your AC responded.
