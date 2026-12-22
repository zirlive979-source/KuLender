package com.kulender.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Typeface
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(28, 48, 28, 28)
        }

        val title = TextView(this).apply {
            text = "KuLender"
            textSize = 32f
            typeface = Typeface.DEFAULT_BOLD
        }

        val subtitle = TextView(this).apply {
            text = "Android-first 3D workspace"
            textSize = 16f
            setPadding(0, 8, 0, 28)
        }

        val status = TextView(this).apply {
            textSize = 14f
            text = if (NativeBridge.load()) {
                NativeBridge.engineStatus()
            } else {
                "Native library unavailable. Check the CMake/NDK build."
            }
            setPadding(0, 8, 0, 24)
        }

        val projectButton = Button(this).apply {
            text = "New Project"
            isEnabled = false
            contentDescription = "New Project (not implemented yet)"
        }

        val note = TextView(this).apply {
            text = "Development scaffold — Blender Core, 3D viewport, Python API, and Roblox import/export are not integrated yet."
            textSize = 13f
            setPadding(0, 24, 0, 0)
        }

        content.addView(title)
        content.addView(subtitle)
        content.addView(status)
        content.addView(projectButton)
        content.addView(note)

        val scroll = ScrollView(this).apply { addView(content) }
        setContentView(scroll)
    }
}
