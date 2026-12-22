# HUMBLE MUSIC V2 – Fixes build (Build 21)

This revision applies the fixes requested after testing the first V2 package:

- Developer page branding uses `HUMBLE Studio` and `Humble Music` capitalization.
- Replaced placeholder initials with the supplied HUMBLE Studio mark and icon artwork for Portfolio, GitHub, and Discord links.
- Restored the About page `Check for Updates` action. Since no official HUMBLE MUSIC release feed is configured yet, it explicitly reports that no official release has been published; it does not query the former SpotUI release feed.
- Library now always displays a `Playlists` section, including an empty-state message and a Create action.
- Added creation of an empty private Spotify playlist and refreshes the Library after successful creation.
- Changed the pinned `Downloaded` label to `Downloads`.
- Kept version name `2.0.0` and increased version code to `21` so this fixes package can be installed over Build 20.

Build verification: Gradle compilation was attempted in the packaging environment but could not start because `services.gradle.org` was unreachable. Please sync and build with Android Studio / JDK 21 before installing.
