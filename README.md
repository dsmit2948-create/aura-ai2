# AURA AI — starter project

This is a starter Android app and FastAPI backend scaffold. It is not a finished production assistant yet.

## Build the Android APK with GitHub Actions
1. Upload the **contents** of this folder to the root of your GitHub repository (not the ZIP file itself).
2. Open the repository's **Actions** tab.
3. Select **Build Android APK** and run the workflow, or push a commit to `main`.
4. When the workflow finishes, open the run and download the `aura-debug-apk` artifact.
5. On Android, open the downloaded APK and allow installation from the browser/files app if prompted.

## Important
- The Android app currently contains a basic Russian-language chat UI scaffold. It does not yet call Claude or provide persistent memory, reminders, or voice conversations.
- Do not put API keys in the Android app or commit them to GitHub.
- The backend is a scaffold. Configure provider model IDs and API keys as server environment variables before enabling model calls.
