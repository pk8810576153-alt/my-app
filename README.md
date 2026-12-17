# StockSaathi (APK)

This is the StockSaathi web app (`app/src/main/assets/index.html`, unchanged) packed inside a small Android app.
Everything runs on the phone. There is no INTERNET permission, no ads and no tracking.

## Get the APK without installing anything (GitHub)
1. Make a free GitHub account and a new repository.
2. Upload EVERYTHING from this folder, including the hidden `.github` folder and `stocksaathi.jks`.
3. Open the Actions tab > "Build StockSaathi APK" > Run workflow.
4. After about 5 to 10 minutes download the artifact "StockSaathi-apk" (a zip with `app-release.apk` inside).

## Or with Android Studio
Open this folder, wait for Gradle sync, then Build > Build APK(s). Output: `app/build/outputs/apk/release/app-release.apk`
(or run `gradle :app:assembleRelease`).

## Important
- Keep `stocksaathi.jks`. Every APK built with the same file installs OVER the old app and keeps your data.
- Your stock data lives inside the app on the phone. Use Settings > Backup now and then.
