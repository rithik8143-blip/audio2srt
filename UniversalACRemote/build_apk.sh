#!/usr/bin/env bash
# Offline APK build used in this environment (no Gradle/Google Maven access).
# Produces the same app as the Gradle project: same sources, assets, manifest.
#   aapt2 (resources) -> kotlinc (code) -> dx (dex) -> zipalign -> apksigner
set -euo pipefail
cd "$(dirname "$0")"
ROOT=$PWD
ANDROID_JAR=${ANDROID_JAR:-/usr/lib/android-sdk/platforms/android-23/android.jar}
KOTLIN_JARS=${KOTLIN_JARS:-/home/claude/tools/kj/run_kotlin_kernel/jars}
KOTLINC_JAR=$KOTLIN_JARS/kotlin-jupyter-kernel-0.19.0-944-all.jar
STDLIB=$KOTLIN_JARS/kotlin-stdlib-2.3.10-RC.jar
VERSION_CODE=1; VERSION_NAME=1.0.0
B=$ROOT/build/offline
rm -rf "$B"; mkdir -p "$B"/{res,classes,gen,stdlib}
M=$ROOT/app/src/main

echo "[1/6] aapt2 compile + link"
# Gradle takes the package from build.gradle.kts (namespace); aapt2 needs it in the manifest.
sed 's#<manifest xmlns:android="http://schemas.android.com/apk/res/android">#<manifest xmlns:android="http://schemas.android.com/apk/res/android" package="com.universalac.remote">#' "$M/AndroidManifest.xml" > "$B/AndroidManifest.xml"
aapt2 compile --dir "$M/res" -o "$B/res.zip"
link() { # $1 = manifest, $2 = output
  aapt2 link "$B/res.zip" -I "$ANDROID_JAR" --manifest "$1" -A "$M/assets" \
    --min-sdk-version 26 --target-sdk-version 34 --version-code $VERSION_CODE --version-name $VERSION_NAME \
    --java "$B/gen" -0 gz -o "$2"
}
link "$B/AndroidManifest.xml" "$B/base-release.apk"
sed 's#<application#<application android:debuggable="true"#' "$B/AndroidManifest.xml" > "$B/AndroidManifest-debug.xml"
link "$B/AndroidManifest-debug.xml" "$B/base-debug.apk"

echo "[2/6] kotlinc"
# No invokedynamic: dx cannot desugar lambdas / indy string concat.
java -Xmx2g -cp "$KOTLINC_JAR" org.jetbrains.kotlin.cli.jvm.K2JVMCompiler -no-stdlib -no-reflect \
  -jvm-target 1.8 -Xlambdas=class -Xsam-conversions=class -Xstring-concat=inline -nowarn \
  -cp "$ANDROID_JAR:$STDLIB" -d "$B/classes" $(find "$M/java" -name '*.kt') "$B/gen"/com/universalac/remote/R.java 2>&1 | grep -v '^Picked up' || true
test -f "$B/classes/com/universalac/remote/ui/MainActivity.class"

echo "[3/6] dex (app + kotlin-stdlib)"
(cd "$B/stdlib" && unzip -q -o "$STDLIB" -x 'META-INF/*')
dalvik-exchange --dex --min-sdk-version=26 --no-strict --output="$B/classes.dex" "$B/classes" "$B/stdlib" 2>&1 | grep -v '^Picked up' || true
test -f "$B/classes.dex"

echo "[4/6] package"
for v in debug release; do
  cp "$B/base-$v.apk" "$B/unaligned-$v.apk"
  (cd "$B" && zip -q -j "unaligned-$v.apk" classes.dex)
done

echo "[5/6] zipalign"
for v in debug release; do zipalign -f -p 4 "$B/unaligned-$v.apk" "$B/aligned-$v.apk"; done

echo "[6/6] sign"
mkdir -p "$ROOT/dist"
apksigner sign --ks "$ROOT/keystore/debug.keystore" --ks-pass pass:android --key-pass pass:android \
  --ks-key-alias androiddebugkey --out "$ROOT/dist/UniversalACRemote-debug.apk" "$B/aligned-debug.apk"
# shellcheck disable=SC1091
source "$ROOT/keystore/release.properties"
apksigner sign --ks "$ROOT/keystore/$storeFile" --ks-pass "pass:$storePassword" --key-pass "pass:$keyPassword" \
  --ks-key-alias "$keyAlias" --v1-signing-enabled true --v2-signing-enabled true --v3-signing-enabled true \
  --out "$ROOT/dist/UniversalACRemote-release.apk" "$B/aligned-release.apk"
rm -f "$ROOT"/dist/*.idsig
ls -la "$ROOT/dist"
