#!/usr/bin/env bash
# Regenerates app/src/main/assets/codes/*.acir.gz from IRremoteESP8266 and
# verifies every key bit-exactly. Needs: git, g++, python3, gzip, kotlinc+java.
#   ./generate.sh            (uses the pinned library commit)
set -euo pipefail
cd "$(dirname "$0")"
LIB_COMMIT=1e2f0f3ef0a93cbf2a8ddb2e95130f8f4c584b3f   # IRremoteESP8266 v2.9.0+ (2026-08-23)
W=work
mkdir -p $W
if [ ! -d $W/IRremoteESP8266 ]; then
  git clone https://github.com/crankyoldgit/IRremoteESP8266 $W/IRremoteESP8266
fi
git -C $W/IRremoteESP8266 checkout -q $LIB_COMMIT
rm -rf $W/lib $W/hook $W/obj && mkdir -p $W/hook $W/obj
cp -r $W/IRremoteESP8266/src $W/lib
# Upstream bug fix: IRHitachiAc296::stateReset() leaves unused bits of byte 13
# uninitialised (random IR bits). Real remotes send 0 there, so zero the state first.
sed -i 's/^void IRHitachiAc296::stateReset(void) {$/void IRHitachiAc296::stateReset(void) {\n  std::memset(_.raw, 0, sizeof(_.raw));/' $W/lib/ir_Hitachi.cpp
grep -q 'std::memset(_.raw, 0, sizeof(_.raw));' $W/lib/ir_Hitachi.cpp
python3 patch_hook.py $W/IRremoteESP8266/test/IRsend_test.h $W/hook/IRsend_test.h
FLAGS="-O2 -std=gnu++14 -DUNIT_TEST -D_IR_LOCALE_=en-AU -I$W/hook -I$W/lib -w"
for f in $W/lib/*.cpp; do g++ $FLAGS -c "$f" -o "$W/obj/$(basename "${f%.cpp}").o" & done; wait
g++ $FLAGS gen.cpp $W/obj/*.o -o $W/gen
(cd $W && ./gen | tee gen_report.txt)
OUT=../../app/src/main/assets/codes
rm -f $OUT/*.acir.gz
for f in $W/packs/*.acir; do gzip -9 -n -c "$f" > "$OUT/$(basename "$f").gz"; done
echo "Packs written to $OUT. Now run the verifier (see ADDING_BRANDS.md):"
echo "  kotlinc ../../app/src/main/java/com/universalac/remote/core/*.kt ../verifier/VerifyPacks.kt -include-runtime -d verifier.jar"
echo "  java -cp verifier.jar VerifyPacksKt $OUT $W/verify ../../app/src/test/resources/golden_samples.txt"
