package com.music.humblemusic.discord

import android.app.Activity
import android.os.Handler
import android.os.Looper
import com.discord.socialsdk.DiscordSocialSdkInit
import com.music.humblemusic.di.SongPlayer

/**
 * Best-effort Discord Rich Presence bridge.
 *
 * Rich Presence uses Discord's Android RPC path and does not request OAuth scopes
 * or call Client.Connect(). Discord must be installed and signed in on the device.
 */
object DiscordPresence {
    private const val APPLICATION_ID = 1584888208209084519L
    private const val UPDATE_INTERVAL_MS = 15_000L

    private val handler = Handler(Looper.getMainLooper())
    @Volatile private var initialized = false
    @Volatile private var latestTitle = ""
    @Volatile private var latestArtist = ""
    @Volatile private var latestAlbum = ""
    @Volatile private var latestArtwork = ""
    @Volatile private var latestPlaying = false

    private val callback = object : Runnable {
        override fun run() {
            if (initialized && latestTitle.isNotBlank()) {
                publish(
                    latestTitle,
                    latestArtist,
                    latestAlbum,
                    latestArtwork,
                    latestPlaying,
                    SongPlayer.getCurrentPosition(),
                    SongPlayer.getDuration()
                )
                nativeRunCallbacks()
            }
            handler.postDelayed(this, UPDATE_INTERVAL_MS)
        }
    }

    @Synchronized
    fun start(activity: Activity) {
        if (!initialized) {
            runCatching {
                // The SDK uses this Activity to bind to Discord's RPC service.
                DiscordSocialSdkInit.setEngineActivity(activity)
                if (nativeInitialize(APPLICATION_ID)) {
                    initialized = true
                    handler.removeCallbacks(callback)
                    handler.post(callback)
                }
            }
        } else {
            // Refresh the Activity reference after activity recreation.
            runCatching { DiscordSocialSdkInit.setEngineActivity(activity) }
        }
    }

    fun update(
        title: String,
        artist: String,
        album: String,
        artwork: String,
        playing: Boolean
    ) {
        latestTitle = title
        latestArtist = artist
        latestAlbum = album
        latestArtwork = artwork
        latestPlaying = playing

        if (!initialized) return
        if (title.isBlank()) {
            runCatching { nativeClear() }
        } else {
            publish(
                title, artist, album, artwork, playing,
                SongPlayer.getCurrentPosition(), SongPlayer.getDuration()
            )
        }
    }

    private fun publish(
        title: String,
        artist: String,
        album: String,
        artwork: String,
        playing: Boolean,
        positionMs: Long,
        durationMs: Long
    ) {
        runCatching {
            nativeUpdate(
                title, artist, album, artwork, playing,
                positionMs.coerceAtLeast(0L), durationMs.coerceAtLeast(0L)
            )
        }
    }

    external fun nativeInitialize(applicationId: Long): Boolean
    external fun nativeUpdate(
        title: String,
        artist: String,
        album: String,
        artwork: String,
        playing: Boolean,
        positionMs: Long,
        durationMs: Long
    )
    external fun nativeClear()
    external fun nativeRunCallbacks()

    init {
        System.loadLibrary("humble_discord")
    }
}
