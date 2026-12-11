# Impex Remote

An unofficial IR remote app for an Impex TV. Not made or endorsed by Impex.

## Features
- One remote layout on a black screen
- Hold a button for 1 second to repeat it (power never repeats)
- Screen stays on while the app is open
- No ads and no internet permission

## Requirements
- Android 5.0 or newer
- An IR blaster that Android recognises

Tested on a Redmi Note 8.

## Build (Ubuntu)
Install `openjdk-21-jdk-headless aapt apksigner zipalign dalvik-exchange zip`,
get an `android.jar` (API 29 or newer) from the Android SDK, then run:

    ANDROID_JAR=/path/to/android.jar KS_PASS=your-password sh build.sh

The APK is written to `out/ImpexRemote.apk`. A signing key (`release.keystore`)
is created on the first build. Keep it private and back it up.
