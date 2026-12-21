# BONKTOOLS — GitHub cloud-build project

## What this project includes
- Standalone BONKTOOLS loader-style home screen with a Launch Bonkout button.
- Player, Fly, Soundboard, Fun, and Settings tabs.
- Local audio file importing and playback.
- MIC OUTPUT / PUSH-TO-TALK preview controls.
- Animated gold-gradient `BONKTOOLS OWNER` badges shown only beside the two configured labels: `@vxfs` and `@nicktheboss567`.
- GitHub Actions workflow that builds a debug APK.

## Build from an iPhone
1. Download and extract this ZIP in the iPhone Files app.
2. Create a GitHub repository named `BONKTOOLS`.
3. Upload all extracted project contents to the repository root. Include the hidden `.github` folder and its `workflows` folder.
4. Commit the upload to the `main` branch.
5. Open the repository's **Actions** tab. Enable workflows if GitHub asks.
6. Select **Build BONKTOOLS APK** and tap **Run workflow**. A push to `main` also starts a build. The workflow installs Java 17 and the Android SDK, runs a clean Gradle build, checks that the APK exists, then uploads it as an artifact.
7. Open the completed run and download the `BONKTOOLS-debug-apk` artifact.
8. Extract the downloaded artifact ZIP to get `app-debug.apk`.

## Important integration limits
This is a standalone Android companion/loader app, not a Bonkout injector. Its Launch Bonkout button uses a placeholder package identifier and may not find the installed game. If it does not, launch Bonkout from the headset library. Root/superuser access by itself does not provide a supported game hook, controller access, or an in-game overlay.

The animated owner badges are currently displayed inside BONKTOOLS beside only the two configured usernames. They do not create player nameplates in Bonkout and are not visible to other players. Making nameplates visible in multiplayer requires an authorized game-side feature/integration.

The soundboard plays imported audio locally. MIC OUTPUT and PUSH-TO-TALK are preview controls only; Android does not automatically route one app's playback into another app's microphone. A compatible, permitted virtual-microphone/audio-routing solution would be required.

Player, flight, ragdoll, and stamina controls are UI previews only and do not modify Bonkout. No public multiplayer gameplay modification is included.

The workflow produces a debug APK, not a Play Store release.

## Build verification
The project includes a GitHub Actions workflow that performs the build on a clean Ubuntu runner. The ZIP itself has not been compiled in this environment, so the first GitHub Actions run is the definitive build check. If that run fails, open its log and share the error for a targeted fix.
