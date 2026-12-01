# SAROTECH Lock Screen

Native Android Kotlin application starter for Android 10+ (API 29+), with Moto G31 / Android 12 as the primary device target.

## Included in this repository
- Eight glass-inspired themes: Liquid, Frosted, Crystal, Obsidian, Aurora, Soft, Titanium and Burgundy
- Preset theme palettes and custom HEX accent color
- Glass intensity, transparency and reflection controls
- Adaptive, Full and Minimal animation modes
- DataStore persistence for theme preferences
- Native Android lock-screen wallpaper picker and apply action
- Notification Listener service declaration and settings shortcut
- Charging connect/disconnect receiver declaration
- Open-Meteo weather API repository (no API key required)
- GitHub Actions workflow to build a debug APK and run unit tests

## Build on GitHub
1. Create a repository named `SAROTECH-LOCK-SCREEN`.
2. Upload/push the full repository contents.
3. Open **Actions** and select **SAROTECH Lock Screen Android Build**.
4. Wait for the workflow to finish.
5. Download `SAROTECH-Lock-Screen-debug` from the workflow run's Artifacts section.

The workflow installs JDK 17, Android SDK platform 35 and Gradle 8.9. It uses the installed Gradle distribution and therefore does not require a committed Gradle wrapper JAR.

## Build locally with Termux
Building Android projects directly on a phone in Termux is not the recommended path because Android SDK setup is large and device-dependent. Use GitHub Actions for the APK build; Termux can be used for Git operations.

## Important Android platform boundaries
- This app does not replace Android Keyguard and does not draw a fake PIN, Pattern or fingerprint screen. Authentication remains with Android.
- `WallpaperManager.FLAG_LOCK` applies the selected image as lock-screen wallpaper where the device/OEM permits it.
- Notification Listener access is optional and must be enabled by the user in Android Settings. The sample service intentionally does not store or display private notification content yet.
- The charging receiver receives power connection events; a persistent lock-screen charging overlay is not started because Android background execution and overlay policies vary by OEM.
- WeatherRepository can fetch Open-Meteo current conditions when supplied latitude/longitude. The location permission and UI flow are not yet wired into the dashboard.
- Depth segmentation is not implemented in this release. It needs an on-device segmentation model and device-specific performance validation.
- Frosted / Liquid Glass are simulated with native layered translucent surfaces and reflection gradients. They are not true real-time backdrop blur.

## Performance
The project avoids continuous background animation and uses simple native views. Actual frame rate, memory and battery use must be measured on the target Moto G31. Full animation mode is optional; Adaptive shortens animation during battery saver.

## Release signing
The workflow currently creates a debug APK. A signed release APK should be added after creating a keystore and storing its credentials in GitHub Actions Secrets. Never commit a keystore or passwords.
