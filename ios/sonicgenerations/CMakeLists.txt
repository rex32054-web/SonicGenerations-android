# Sonic Generations - ReXGlue Recompiled Project
# Android ARM64 build

cmake_minimum_required(VERSION 3.25)

project(sonicgenerations VERSION 1.0.0 LANGUAGES CXX)

# =============================================================================
# Android platform validation
# =============================================================================

if(NOT ANDROID)
    message(FATAL_ERROR
        "This CMakeLists.txt is configured for Android builds only.")
endif()

if(NOT ANDROID_ABI STREQUAL "arm64-v8a")
    message(FATAL_ERROR
        "Unsupported Android ABI: ${ANDROID_ABI}. "
        "Sonic Generations requires arm64-v8a.")
endif()

# =============================================================================
# C++ configuration
# =============================================================================

set(CMAKE_CXX_STANDARD 23)
set(CMAKE_CXX_STANDARD_REQUIRED ON)
set(CMAKE_CXX_EXTENSIONS OFF)

add_compile_options(
    "-ffile-prefix-map=${CMAKE_CURRENT_SOURCE_DIR}=sonicgenerations"
)

# =============================================================================
# ReXGlue SDK
# =============================================================================

include(generated/rexglue.cmake)

# =============================================================================
# Sonic Generations shared library
# =============================================================================

add_library(sonicgenerations SHARED
    src/main.cpp
    src/frame_rate.cpp
    src/spin_waits.cpp
    src/mods/cri_utf.cpp
    src/mods/crilayla.cpp
    src/mods/cpk_overlay.cpp
    src/mods/hedge_archive.cpp
    src/mods/ini.cpp
    src/mods/mod_database.cpp
    src/mods/mod_loader.cpp
)

# =============================================================================
# Generated recompilation source
# =============================================================================

set_source_files_properties(
    "${CMAKE_CURRENT_SOURCE_DIR}/generated/default/sonicgenerations_register.cpp"
    PROPERTIES
        COMPILE_OPTIONS "-O0;-mllvm;-global-isel=0"
        SKIP_PRECOMPILE_HEADERS ON
)

# =============================================================================
# Android configuration
# =============================================================================

target_compile_definitions(sonicgenerations PRIVATE
    REXGLUE_ANDROID=1
)

rexglue_setup_target(
    sonicgenerations
    GPU_PLUGINS xenos
)

# =============================================================================
# Android shared library properties
# =============================================================================

set_target_properties(sonicgenerations PROPERTIES
    OUTPUT_NAME "sonicgenerations"
    CXX_STANDARD 23
    CXX_STANDARD_REQUIRED ON
    POSITION_INDEPENDENT_CODE ON
    LIBRARY_OUTPUT_DIRECTORY "${CMAKE_LIBRARY_OUTPUT_DIRECTORY}"
)

message(STATUS "==========================================")
message(STATUS " Sonic Generations - Android ARM64")
message(STATUS " ABI: ${ANDROID_ABI}")
message(STATUS " API: ${ANDROID_PLATFORM}")
message(STATUS " Output: libsonicgenerations.so")
message(STATUS " Vulkan: enabled through ReXGlue SDK")
message(STATUS " GPU plugin: Xenos")
message(STATUS "==========================================")