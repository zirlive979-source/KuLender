#include <jni.h>
#include <string>
#include "core_state.hpp"

extern "C" JNIEXPORT jstring JNICALL
Java_com_kulender_app_NativeBridge_nativeCoreStatus(JNIEnv* env, jobject) {
    const auto status = kulender::core_status();
    return env->NewStringUTF(status.c_str());
}
