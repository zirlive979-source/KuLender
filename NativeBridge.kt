package com.kulender.app

object NativeBridge {
    private val loaded: Boolean = try {
        System.loadLibrary("kulender_native")
        true
    } catch (_: UnsatisfiedLinkError) {
        false
    }

    external fun nativeCoreStatus(): String

    fun coreStatus(): String = if (loaded) nativeCoreStatus()
        else "Native bridge unavailable. Blender Core has not been linked."
}
