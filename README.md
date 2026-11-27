# Movies App for Android

A Java Android app that displays a local movie catalog with posters, titles, and release years.

## Build and run

Open the repository root in Android Studio. Use JDK 21 for Gradle and install Android SDK Platform 36.1 through SDK Manager. Run the `app` configuration on a device or emulator running Android 12 (API 31) or later.

From PowerShell, build the debug APK and run the JVM tests with:

```powershell
.\gradlew.bat assembleDebug testDebugUnitTest
```

On macOS or Linux, use `./gradlew assembleDebug testDebugUnitTest`. The APK is generated at `app/build/outputs/apk/debug/app-debug.apk`.
