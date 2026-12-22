cmake_minimum_required(VERSION 3.22.1)
project(humble_discord_presence LANGUAGES C CXX)

add_library(humble_discord SHARED discord_presence.cpp)
target_compile_features(humble_discord PRIVATE cxx_std_17)

find_package(discord_partner_sdk REQUIRED CONFIG)
find_library(android-log log)

target_link_libraries(
    humble_discord
    PRIVATE
    discord_partner_sdk::discord_partner_sdk
    ${android-log}
)
