# HUMBLE MUSIC – Update publishing guide

The Android app checks **only** this repository:

`https://github.com/humblelyy/Humble-Music-Player-`

API endpoint:

`https://api.github.com/repos/humblelyy/Humble-Music-Player-/releases/latest`

## Publishing a release

1. Build the signed `release` APK for the app.
2. Increase both `versionName` and `versionCode` in `app/build.gradle.kts`.
   - Example: `2.0.0` / `22` -> `2.1.0` / `22`.
   - Never reuse or decrease a `versionCode`.
3. Create a GitHub Release in `humblelyy/Humble-Music-Player-`.
4. Use a semantic tag such as `v2.1.0`.
5. Upload at least one `.apk` file to the release assets.
6. Publish the release (not draft, not prerelease).

The app will not announce a release until the release is published and an uploaded APK asset is present. It compares the release tag with the installed `versionName`. The Update action opens:

`https://humblemusic.vercel.app/download`

## Update behavior

- Automatic checks are throttled to once every six hours.
- About → Check for Updates bypasses the six-hour interval.
- The popup has Update and Skip this version.
- Skipping remembers that release tag; a later version can still be offered.
- Network errors and missing/unpublished releases fail closed: no false update prompt.
- The app does not silently download or install APKs.

## Signing is essential

All public updates must be signed with the **same private release keystore** as the installed app. Keep the keystore and passwords private and backed up. Do not commit them to GitHub or include them in this source ZIP.

The current Gradle configuration falls back to the machine's debug key if `keystore.properties` is absent. That is suitable only for local testing on the same machine, not for public distribution. Configure a stable private release keystore before publishing the first public APK. Existing debug-signed test installs generally cannot be upgraded by an APK signed with a different release key; uninstalling may remove local app data.
