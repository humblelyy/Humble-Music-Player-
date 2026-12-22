# Karaoke smoothness update

- Replaced 250ms lyric playback polling with Compose display-frame-clock sampling.
- Removed the +250ms early activation bias so line changes follow the actual player position.
- Kept scrolling keyed to active-line changes so it does not restart on every rendered frame.

Note: the current lyrics data model provides line timestamps only. This smooths the line-level sweep; true word-by-word karaoke still requires word-level timestamps from the lyrics source.
