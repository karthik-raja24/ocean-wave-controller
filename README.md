# Ocean Wave Controller: IR diagnostic

Checks whether your phone has an IR blaster and which carrier frequencies it supports.
It never transmits. GitHub builds the APK, so nothing needs installing on your laptop.

## Upload to GitHub
1. Right-click the downloaded ZIP > **Extract All**. Open the `OceanWaveController` folder
   until you see `app`, `.github`, `settings.gradle`, `build.gradle` and `README.md`.
2. Open https://github.com/karthik-raja24/ocean-wave-controller in Chrome or Edge and sign in.
3. Click **Add file > Upload files** (on an empty repo, click **uploading an existing file**).
4. Select everything *inside* the folder (Ctrl+A), including `.github`, and drag it onto the page.
   Drag, rather than "choose your files", so the folder structure is kept.
   Do not drag the outer folder or the ZIP.
5. Write a commit message, choose **Commit directly to the main branch**, click **Commit changes**.

## Check the hidden .github folder
The repo must show `.github/workflows/build-apk.yml`. If it is missing:
**Add file > Create new file**, type `.github/workflows/build-apk.yml` as the name
(each `/` creates a folder), paste the file's contents from VS Code, and commit to main.

## Build
1. Open the **Actions** tab. Committing to main starts a build automatically.
2. To run it yourself: **Build APK > Run workflow > main > Run workflow**.
3. Wait for a green tick (usually a few minutes). For a red cross, open the run, open the
   failed step and copy the error text.

## Download and install
1. Open the successful run, scroll to **Artifacts**, click **ocean-wave-diagnostic-debug**
   (you must be signed in).
2. Extract the downloaded ZIP to get `app-debug.apk`.
3. Connect the phone by USB, choose **File transfer**, and copy the APK to `Download`.
   (Or upload it to Google Drive and download it on the phone.)
4. On the phone, open the APK in the file manager. Allow **Install unknown apps** for that app
   if asked. Play Protect may warn about an unknown developer; this is your own debug build.
5. Open **Ocean Wave Diagnostic**. Afterwards you can turn the install permission off again.

A later build may refuse to install over this one because each cloud runner can create a
different debug key. Uninstall the old app first.
