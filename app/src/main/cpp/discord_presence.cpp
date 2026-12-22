#include <jni.h>
#include <chrono>
#include <cstdint>
#include <memory>
#include <mutex>
#include <string>

#define DISCORDPP_IMPLEMENTATION
#include "discordpp.h"

namespace {
std::unique_ptr<discordpp::Client> g_client;
std::mutex g_mutex;

std::string JString(JNIEnv* env, jstring value) {
    if (value == nullptr) return {};
    const char* chars = env->GetStringUTFChars(value, nullptr);
    if (chars == nullptr) return {};
    std::string result(chars);
    env->ReleaseStringUTFChars(value, chars);
    return result;
}
}

extern "C" JNIEXPORT jboolean JNICALL
Java_com_music_humblemusic_discord_DiscordPresence_nativeInitialize(
    JNIEnv*, jobject, jlong applicationId) {
    std::lock_guard<std::mutex> lock(g_mutex);
    try {
        if (!g_client) {
            g_client = std::make_unique<discordpp::Client>();
        }
        g_client->SetApplicationId(static_cast<uint64_t>(applicationId));
        return JNI_TRUE;
    } catch (...) {
        return JNI_FALSE;
    }
}

extern "C" JNIEXPORT void JNICALL
Java_com_music_humblemusic_discord_DiscordPresence_nativeUpdate(
    JNIEnv* env, jobject,
    jstring titleValue, jstring artistValue, jstring albumValue,
    jstring artworkValue, jboolean playing, jlong positionMs, jlong durationMs) {
    std::lock_guard<std::mutex> lock(g_mutex);
    if (!g_client) return;

    const std::string title = JString(env, titleValue);
    const std::string artist = JString(env, artistValue);
    const std::string album = JString(env, albumValue);
    const std::string artwork = JString(env, artworkValue);

    if (title.empty()) {
        g_client->ClearRichPresence();
        return;
    }

    discordpp::Activity activity;
    activity.SetType(discordpp::ActivityTypes::Listening);
    activity.SetDetails(title);
    activity.SetState(artist.empty() ? (playing ? "Playing" : "Paused")
                                     : artist + (playing ? " · Playing" : " · Paused"));

    discordpp::ActivityAssets assets;
    if (!artwork.empty() &&
        (artwork.rfind("https://", 0) == 0 || artwork.rfind("http://", 0) == 0)) {
        assets.SetLargeImage(artwork);
    }
    if (!album.empty()) assets.SetLargeText(album);
    assets.SetSmallImage(std::string("humble_music"));
    assets.SetSmallText(std::string("HUMBLE MUSIC"));
    activity.SetAssets(std::move(assets));

    if (playing && durationMs > 0) {
        const auto now = std::chrono::duration_cast<std::chrono::milliseconds>(
            std::chrono::system_clock::now().time_since_epoch()).count();
        const uint64_t safePosition = static_cast<uint64_t>(
            positionMs < 0 ? 0 : positionMs);
        const uint64_t safeDuration = static_cast<uint64_t>(durationMs);
        const uint64_t start = static_cast<uint64_t>(now) > safePosition
            ? static_cast<uint64_t>(now) - safePosition : 0;
        discordpp::ActivityTimestamps timestamps;
        timestamps.SetStart(start);
        if (safeDuration > safePosition) {
            timestamps.SetEnd(static_cast<uint64_t>(now) + safeDuration - safePosition);
        }
        activity.SetTimestamps(std::move(timestamps));
    }

    discordpp::ActivityButton button;
    button.SetLabel("GET HUMBLE MUSIC");
    button.SetUrl("https://humblemusic.vercel.app/");
    activity.AddButton(std::move(button));

    g_client->UpdateRichPresence(std::move(activity),
        [](discordpp::ClientResult) {
            // Discord RPC is best-effort; no user-facing error is needed.
        });
}

extern "C" JNIEXPORT void JNICALL
Java_com_music_humblemusic_discord_DiscordPresence_nativeClear(JNIEnv*, jobject) {
    std::lock_guard<std::mutex> lock(g_mutex);
    if (g_client) g_client->ClearRichPresence();
}

extern "C" JNIEXPORT void JNICALL
Java_com_music_humblemusic_discord_DiscordPresence_nativeRunCallbacks(JNIEnv*, jobject) {
    std::lock_guard<std::mutex> lock(g_mutex);
    discordpp::RunCallbacks();
}
