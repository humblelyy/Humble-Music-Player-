# HUMBLE MUSIC — Prototype V1

Base project: Spotui-main source archive.

## Included changes
- App display name, application ID and namespace changed to HUMBLE MUSIC / `com.music.humblemusic`.
- Version set to `1.0.0` (versionCode `19`).
- Replaced launcher artwork with the supplied green liquid-glass App Icon asset.
- Added supplied white HUMBLE mark to the center slot in the Home / Search / Studio / Library bottom navigation. The Studio mark opens a full-screen Developer page.
- Developer page includes Mahesh Madhav, portfolio, GitHub, Discord, version/build details, update check, and Support HUMBLE STUDIO.
- Support action launches Android's UPI intent chooser with the provided UPI ID and HUMBLE STUDIO payment note. It does not copy the UPI ID.
- Library now filters the visible list to Liked Songs, Downloads and playlists; Listening History and Local Files tiles were removed.
- History shortcut removed from the Home shortcut pills.
- Update popup has Update and Skip this version only. Update opens `https://humblemusic.vercel.app/download`.
- Existing six-hour GitHub release check and Home update pill retained.

## Important testing notes
- This is a source prototype ZIP, not a verified APK. Gradle build could not run in the packaging environment because the Gradle 8.6 distribution was not cached and external network access was unavailable (`UnknownHostException: services.gradle.org`).
- Open in Android Studio, allow Gradle sync, then run the `devDebug` variant. Report any build errors before device testing.
- Test Spotify login/session restore, search, playback/background playback, playlists, downloads, liked songs, Home update pill, update prompt/skip, Developer links, and UPI chooser.
- The application ID changed from `com.music.spotui` to `com.music.humblemusic`; Android will install it as a separate app, not update the old SpotUI installation.
- GitHub release metadata is still read from the original Spotui release API. The Update button itself redirects to the HUMBLE MUSIC website download page as requested.
