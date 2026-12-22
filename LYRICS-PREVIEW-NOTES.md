# Lyrics Preview implementation notes

HUMBLE MUSIC 2.0.2 adds native Compose presentation modes inspired by the interaction patterns explored by Spicy Lyrics.

This is an independent Kotlin/Compose implementation. No Spicy Lyrics source files were copied. The reference project is licensed under AGPL-3.0; review that license before incorporating any of its source code directly into HUMBLE MUSIC.

Word Flow uses a smooth, continuously animated karaoke-style sweep across the active lyric line. The current provider model exposes line timestamps rather than per-word timestamps, so the sweep is interpolated across each line; exact sung-word timing requires word/syllable timestamps from a provider that exposes them. Static mode has been removed; Line Sync remains available.


## Update — December 2026

The active line now has a continuous karaoke sweep driven by the current playback
position and the next lyric-line timestamp. The completed portion is bright while
the upcoming portion remains softly dimmed, with a subtle active-line scale emphasis.
This is line-progress interpolation, not provider-supplied word/syllable timing.
