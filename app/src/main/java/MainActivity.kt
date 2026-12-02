package com.example.androidsendtogithub

import android.app.Activity
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.TOP
            setPadding(4, 18, 4, 4)
            setBackgroundColor(Color.rgb(247, 246, 240))
        }

        val row = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
        }

        val labels = listOf(
            "Import Project Folder",
            "Replace",
            "Add Files Folders",
            "Creat Folders",
            "Creat File",
            "Creat Line File",
            "Delete"
        )

        labels.forEachIndexed { index, label ->
            val isDelete = index == labels.lastIndex
            val button = TextView(this).apply {
                text = label
                gravity = Gravity.CENTER
                textSize = 8f
                setTextColor(Color.rgb(48, 48, 44))
                setPadding(1, 9, 1, 9)
                maxLines = 4
                background = GradientDrawable(
                    GradientDrawable.Orientation.TOP_BOTTOM,
                    if (isDelete)
                        intArrayOf(Color.rgb(255, 224, 222), Color.rgb(239, 184, 181))
                    else
                        intArrayOf(Color.rgb(255, 255, 249), Color.rgb(232, 230, 218))
                ).apply {
                    cornerRadius = 8f
                    setStroke(1, if (isDelete) Color.rgb(215, 151, 147) else Color.rgb(190, 188, 177))
                }
                elevation = 5f
                isClickable = false
                isFocusable = false
            }
            val params = LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f)
            params.setMargins(1, 0, 1, 0)
            row.addView(button, params)
        }

        root.addView(row, LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        ))
        setContentView(root)
    }
}
