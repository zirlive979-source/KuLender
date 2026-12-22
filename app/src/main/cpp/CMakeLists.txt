cmake_minimum_required(VERSION 3.22.1)
project(kulender_native LANGUAGES C CXX)

add_library(
    kulender_native
    SHARED
    native_bridge.cpp
)

target_compile_features(kulender_native PRIVATE cxx_std_17)
target_compile_options(kulender_native PRIVATE -Wall -Wextra)
