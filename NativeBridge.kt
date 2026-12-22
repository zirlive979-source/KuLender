
package com.kulender.app

object NativeBridge {

    private val loaded: Boolean = try {
        System.loadLibrary("kulender_native")
        true
    } catch (_: UnsatisfiedLinkError) {
        false
    }

    external fun nativeCoreStatus(): String

    fun coreStatus(): String {
        if (!loaded) {
            return "Native bridge unavailable. Blender Core is not linked."
        }

        return try {
            nativeCoreStatus()
        } catch (_: UnsatisfiedLinkError) {
            "Native function unavailable."
        }
    }
}
