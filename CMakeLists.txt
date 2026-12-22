cmake_minimum_required(VERSION 3.22.1)
project(kulender_native LANGUAGES C CXX)

add_library(kulender_native SHARED
    src/kulender_jni.cpp
    src/core_state.cpp
)
target_include_directories(kulender_native PRIVATE include)
target_compile_features(kulender_native PRIVATE cxx_std_20)

# The app must not claim Blender functionality unless a real Android-compatible
# Blender build is supplied here. Expected future target:
#   imported Blender library + required dependency libraries.
set(BLENDER_ANDROID_ROOT "" CACHE PATH "Path to a completed Android Blender build")
if(BLENDER_ANDROID_ROOT)
    message(FATAL_ERROR "Blender integration is not wired yet. See docs/BLENDER_PORTING.md; do not link an arbitrary desktop libblender.")
endif()
