package com.kulender.app

/**
 * Thin JNI boundary. The current native library only reports its scaffold status.
 * Replace/extend this API when the real Blender integration is implemented.
 */
object NativeBridge {
    private var loaded = false

    fun load(): Boolean {
        if (loaded) return true
        return try {
            System.loadLibrary("kulender_native")
            loaded = true
            true
        } catch (_: UnsatisfiedLinkError) {
            false
        }
    }

    external fun engineStatus(): String
}
