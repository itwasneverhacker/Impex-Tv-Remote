#!/bin/sh
set -e
JAR=${ANDROID_JAR:?set ANDROID_JAR to an android.jar, API 29 or newer}
: ${KS_PASS:?set KS_PASS to your keystore password, 6+ characters}
export KS_PASS
rm -rf out; mkdir -p out/classes
javac -nowarn -source 8 -target 8 -bootclasspath $JAR -d out/classes src/com/myremote/impex7/*.java
dalvik-exchange --dex --output=out/classes.dex out/classes
aapt package -f -M AndroidManifest.xml -S res -I $JAR --min-sdk-version 21 --target-sdk-version 33 --version-code 6 --version-name 1.5 -F out/u.apk
(cd out && zip -q u.apk classes.dex)
zipalign -f 4 out/u.apk out/a.apk
[ -f release.keystore ] || keytool -genkeypair -keystore release.keystore -storepass:env KS_PASS -keypass:env KS_PASS -alias r -keyalg RSA -keysize 2048 -validity 10000 -dname CN=MyRemote
apksigner sign --ks release.keystore --ks-pass env:KS_PASS --out out/ImpexRemote.apk out/a.apk
