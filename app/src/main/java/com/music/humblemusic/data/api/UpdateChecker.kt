
package com.music.humblemusic.data.api

import android.content.Context
import okhttp3.OkHttpClient
import okhttp3.Request
import org.json.JSONObject
import java.util.concurrent.TimeUnit

/**
 * Checks only the official HUMBLE MUSIC GitHub repository.
 *
 * A release is eligible only when GitHub marks it as published and
 * it contains an uploaded APK asset.
 */
object UpdateChecker {

    const val DOWNLOAD_PAGE =
        "https://humblemusic.vercel.app/download"

    const val RELEASES_API =
        "https://api.github.com/repos/humblelyy/Humble-Music-Player-/releases/latest"

    private const val PREFS = "humble_music_updates"
    private const val KEY_LAST_CHECK = "last_check_ms"
    private const val KEY_SKIPPED_VERSION = "skipped_version"
    private const val KEY_CACHED_VERSION = "cached_version"
    private const val KEY_CACHED_NOTES = "cached_notes"
    private const val CHECK_INTERVAL_MS = 6L * 60L * 60L * 1000L

    private val client: OkHttpClient by lazy {
        OkHttpClient.Builder()
            .connectTimeout(10, TimeUnit.SECONDS)
            .readTimeout(10, TimeUnit.SECONDS)
            .callTimeout(15, TimeUnit.SECONDS)
            .build()
    }

    data class Update(
        val version: String,
        val url: String = DOWNLOAD_PAGE,
        val releaseNotes: String = ""
    )

    /**
     * Compares version numbers numerically.
     * Returns true when latest is newer than current.
     */
    fun isNewer(latest: String, current: String): Boolean {
        val latestVersion = latest.trim()
            .removePrefix("v")
            .removePrefix("V")

        val currentVersion = current.trim()
            .removePrefix("v")
            .removePrefix("V")

        if (latestVersion.isBlank() || currentVersion.isBlank()) {
            return false
        }

        val latestParts = latestVersion.substringBefore("-").split(".")
        val currentParts = currentVersion.substringBefore("-").split(".")

        if (
            latestParts.any { it.toIntOrNull() == null } ||
            currentParts.any { it.toIntOrNull() == null }
        ) {
            return false
        }

        return compareVersions(latestVersion, currentVersion) > 0
    }

    private fun compareVersions(left: String, right: String): Int {
        val a = left.substringBefore("-").split(".").map { it.toInt() }
        val b = right.substringBefore("-").split(".").map { it.toInt() }

        for (i in 0 until maxOf(a.size, b.size)) {
            val av = a.getOrElse(i) { 0 }
            val bv = b.getOrElse(i) { 0 }

            if (av != bv) return av.compareTo(bv)
        }

        val aPre = left.contains("-")
        val bPre = right.contains("-")

        return when {
            aPre == bPre -> 0
            aPre -> -1
            else -> 1
        }
    }

    /**
     * Call from Dispatchers.IO.
     * Returns null when no newer eligible release is available.
     */
    fun check(
        context: Context,
        current: String,
        force: Boolean = false
    ): Update? {

        val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        val now = System.currentTimeMillis()
        val lastCheck = prefs.getLong(KEY_LAST_CHECK, 0L)

        if (!force && now - lastCheck < CHECK_INTERVAL_MS) {
            val cachedVersion = prefs.getString(KEY_CACHED_VERSION, null)

            if (
                !cachedVersion.isNullOrBlank() &&
                isNewer(cachedVersion, current)
            ) {
                return Update(
                    version = cachedVersion,
                    url = DOWNLOAD_PAGE,
                    releaseNotes = prefs.getString(KEY_CACHED_NOTES, "").orEmpty()
                )
            }

            return null
        }

        val request = Request.Builder()
            .url(RELEASES_API)
            .header("Accept", "application/vnd.github+json")
            .header("X-GitHub-Api-Version", "2022-11-28")
            .header("User-Agent", "Humble-Music-Android")
            .get()
            .build()

        return try {
            client.newCall(request).execute().use { response ->

                prefs.edit()
                    .putLong(KEY_LAST_CHECK, now)
                    .apply()

                if (!response.isSuccessful) {
                    prefs.edit()
                        .remove(KEY_CACHED_VERSION)
                        .remove(KEY_CACHED_NOTES)
                        .apply()
                    return null
                }

                val body = response.body?.string() ?: return null
                val release = JSONObject(body)

                if (
                    release.optBoolean("draft", true) ||
                    release.optBoolean("prerelease", true)
                ) {
                    prefs.edit()
                        .remove(KEY_CACHED_VERSION)
                        .remove(KEY_CACHED_NOTES)
                        .apply()
                    return null
                }

                val tag = release.optString("tag_name").trim()
                val latestVersion = tag.removePrefix("v").removePrefix("V")

                if (
                    latestVersion.isBlank() ||
                    !isNewer(latestVersion, current)
                ) {
                    prefs.edit()
                        .remove(KEY_CACHED_VERSION)
                        .remove(KEY_CACHED_NOTES)
                        .apply()
                    return null
                }

                val assets = release.optJSONArray("assets") ?: return null

                val hasApk = (0 until assets.length()).any { index ->
                    val asset = assets.optJSONObject(index) ?: return@any false

                    asset.optString("name").endsWith(".apk", ignoreCase = true) &&
                            asset.optString("state") == "uploaded"
                }

                if (!hasApk) {
                    prefs.edit()
                        .remove(KEY_CACHED_VERSION)
                        .remove(KEY_CACHED_NOTES)
                        .apply()
                    return null
                }

                val notes = release.optString("body").trim()

                prefs.edit()
                    .putString(KEY_CACHED_VERSION, latestVersion)
                    .putString(KEY_CACHED_NOTES, notes)
                    .apply()

                Update(
                    version = latestVersion,
                    url = DOWNLOAD_PAGE,
                    releaseNotes = notes
                )
            }
        } catch (_: Exception) {
            null
        }
    }

    fun shouldPrompt(context: Context, update: Update): Boolean {
        val skipped = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .getString(KEY_SKIPPED_VERSION, null)

        return skipped != update.version
    }

    fun skip(context: Context, update: Update) {
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .edit()
            .putString(KEY_SKIPPED_VERSION, update.version)
            .apply()
    }

    fun clearSkippedVersion(context: Context) {
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .edit()
            .remove(KEY_SKIPPED_VERSION)
            .apply()
    }
}
