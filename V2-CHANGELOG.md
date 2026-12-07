# HUMBLE MUSIC — Version 2.0.0 (Build 20)

Base: HUMBLE MUSIC Prototype V1, derived from the supplied Spotui-main project.

## Implemented in source
- Integrated the supplied `humble_splash.mp4` as a silent, one-time-per-launch startup animation, with completion/error fallback to the app.
- Replaced Home, Search and Library bottom navigation artwork with the three supplied custom PNG icons; retained the central HUMBLE STUDIO logo entry.
- Removed the Home update version pill and disabled all legacy SpotUI GitHub release polling. No unrelated SpotUI release should be presented as a HUMBLE MUSIC update.
- Removed the Wrapped home section/pill from the Home screen. Wrapped implementation/routes remain in the source but are no longer surfaced from Home.
- Reworked the Developer/About page with a cleaner profile layout and branded link marks for Portfolio, GitHub and Discord. Removed the Check for Updates button.
- Changed the global accent from blue to olive and disabled Android dynamic colors so the app keeps its brand palette.
- Removed the Christmas theme control and seasonal snow/frost overlay.
- Set Wi-Fi, cellular and download quality defaults to Lossless. A one-time migration applies these defaults on first V2 launch; subsequent user changes are preserved.
- Version set to 2.0.0 / versionCode 20.

## Not yet integrated
- Discord Rich Presence is not wired into this build. It requires a Discord Developer Application ID and SDK/app configuration; those credentials were not supplied.
- Automatic updates remain disabled until HUMBLE MUSIC has its own official release feed.

## Build and device verification
This archive contains the Android Studio source project. Device-level playback, Spotify authentication, download/FLAC source availability, UPI chooser behavior and the splash rendering must be tested on a physical Android device.
