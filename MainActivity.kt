
package com.kulender.app

import android.app.Activity
import android.app.AlertDialog
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.view.View
import android.widget.*
import android.content.Intent
import android.net.Uri

class MainActivity : Activity() {

    private lateinit var root: LinearLayout
    private lateinit var workspace: TextView

    private val bg = Color.rgb(18, 20, 25)
    private val panel = Color.rgb(30, 34, 42)
    private val white = Color.WHITE

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(20, 24, 20, 20)
            setBackgroundColor(bg)
        }

        val header = TextView(this).apply {
            text = "KuLender"
            textSize = 28f
            setTextColor(white)
            setPadding(0, 8, 0, 4)
        }

        val subtitle = TextView(this).apply {
            text = "3D Creation Workspace"
            textSize = 13f
            setTextColor(Color.LTGRAY)
        }

        val status = TextView(this).apply {
            text = NativeBridge.coreStatus()
            textSize = 12f
            setTextColor(Color.rgb(180, 190, 205))
            setPadding(0, 16, 0, 16)
        }

        workspace = TextView(this).apply {
            text = "Welcome to KuLender\n\nCreate a project or open an existing file."
            textSize = 16f
            gravity = Gravity.CENTER
            setTextColor(white)
            setBackgroundColor(panel)
            setPadding(20, 40, 20, 40)
        }

        root.addView(header)
        root.addView(subtitle)
        root.addView(status)

        addButton("New Project") {
            showNewProjectDialog()
        }

        addButton("Open Project") {
            openProject()
        }

        addButton("3D Workspace") {
            showWorkspace(
                "3D Workspace",
                "Viewport is not connected to Blender Core yet."
            )
        }

        addButton("Modeling Tools") {
            showWorkspace(
                "Modeling Tools",
                "Modeling operations require Blender Core integration."
            )
        }

        addButton("Settings") {
            showWorkspace(
                "Settings",
                "KuLender Android settings."
            )
        }

        val spacer = View(this)
        root.addView(
            spacer,
            LinearLayout.LayoutParams(1, 20)
        )

        root.addView(
            workspace,
            LinearLayout.LayoutParams(-1, 0, 1f)
        )

        setContentView(root)
    }

    private fun addButton(
        label: String,
        action: () -> Unit
    ) {
        val button = Button(this).apply {
            text = label
            textSize = 14f
            isAllCaps = false
            setTextColor(white)
            setBackgroundColor(panel)

            isClickable = true
            isFocusable = true

            setOnClickListener {
                Toast.makeText(
                    this@MainActivity,
                    "$label berhasil diklik",
                    Toast.LENGTH_SHORT
                ).show()

                action()
            }
        }

        val params = LinearLayout.LayoutParams(
            -1,
            54
        ).apply {
            bottomMargin = 8
        }

        root.addView(button, params)
    }

    private fun showNewProjectDialog() {
        val input = EditText(this).apply {
            hint = "Project name"
            setSingleLine(true)
        }

        AlertDialog.Builder(this)
            .setTitle("New Project")
            .setView(input)
            .setPositiveButton("Create") { _, _ ->
                val name = input.text.toString()
                    .trim()
                    .ifEmpty { "Untitled" }

                showWorkspace(
                    "Project: $name",
                    "Project session created.\n\n" +
                    "Native .blend creation is not implemented yet."
                )
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun openProject() {
        val intent = Intent(Intent.ACTION_OPEN_DOCUMENT).apply {
            addCategory(Intent.CATEGORY_OPENABLE)
            type = "*/*"
        }

        try {
            startActivityForResult(intent, 100)
        } catch (_: Exception) {
            showWorkspace(
                "Open Project",
                "File picker unavailable."
            )
        }
    }

    @Deprecated("Legacy Android activity result callback")
    override fun onActivityResult(
        requestCode: Int,
        resultCode: Int,
        data: Intent?
    ) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == 100 && resultCode == RESULT_OK) {
            val uri: Uri? = data?.data

            if (uri != null) {
                showWorkspace(
                    "Selected File",
                    uri.lastPathSegment ?: uri.toString()
                )
            }
        }
    }

    private fun showWorkspace(
        title: String,
        message: String
    ) {
        workspace.text = "$title\n\n$message"
    }
}
