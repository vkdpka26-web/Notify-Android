NOTIFY – BUILD THE ANDROID APK USING ONLY YOUR PHONE

This is an Android project for Notify. GitHub Actions builds the APK online, so you do not need a computer.

PHONE STEPS
1. In Chrome, sign in at github.com (create a free account if needed).
2. Tap + > New repository. Name it notify-android. Choose Public and create it.
3. Extract this ZIP on your phone. In the new repository, use Add file > Upload files. Select the extracted project CONTENTS (settings.gradle, build.gradle, app folder, .github folder, etc.). Do not upload the ZIP itself. Include the hidden .github folder.
4. Commit the files to the main branch.
5. Tap Actions > Build Notify APK > Run workflow.
6. Wait for the green success mark. Open the workflow run > Artifacts > Notify-Android-APK and download it.
7. Extract the artifact ZIP to get app-debug.apk. Tap it to install. Allow Android's “Install unknown apps” permission if asked.
8. Open Notify and allow notifications. Allow “Alarms & reminders” / exact alarms when prompted.
9. On Vivo, set Notify battery use to Unrestricted and allow background activity/auto-start if those options are available.

NOTES
- GitHub Actions is free for public repositories within GitHub's usage limits.
- The app stores routine data on the phone. The native alarm bridge schedules weekly repeating exact alarms and restores them after reboot.
- Test a reminder 2–3 minutes ahead before relying on it. Android/Vivo battery restrictions can still affect delivery.
- If the mobile file picker hides .github, use GitHub's Add file > Create new file and create .github/workflows/android.yml, then paste the contents from the included workflow file.
