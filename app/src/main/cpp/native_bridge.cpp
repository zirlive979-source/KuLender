#include <jni.h>
#include <string>

extern "C"
JNIEXPORT jstring JNICALL
Java_com_kulender_app_NativeBridge_engineStatus(JNIEnv* env, jobject /* thiz */) {
    const std::string status =
        "KuLender native bridge loaded. Blender Core is not integrated yet.";
    return env->NewStringUTF(status.c_str());
}
