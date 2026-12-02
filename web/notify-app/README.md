# Notify – Daily Routine Reminder

A free, offline-capable installable web app (PWA). Routines are stored locally in the browser.

## Run locally
Open `index.html` for basic preview. For PWA installation and service-worker offline caching, serve this folder over HTTPS or localhost.

## Publish free
Deploy this folder to a free static host such as GitHub Pages or Cloudflare Pages. After deployment, open the HTTPS site in Chrome on Android → browser menu → Install app / Add to Home screen.

## Notifications limitation
The current version checks reminder times while the app page is open. Browsers do not reliably allow a PWA to run JavaScript timers while fully closed. For dependable background alarms on Android, package a native Android app and use Android AlarmManager/local notifications, or add a push-notification backend.

## Android APK
This folder is the web/PWA version, not a compiled APK. To produce an APK, wrap the app with Capacitor in an Android project and implement native scheduled local notifications. Android Studio/SDK is required to build and sign the APK.
