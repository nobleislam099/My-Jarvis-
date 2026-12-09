package com.noble.myjarvis

import android.app.Activity
import android.graphics.Color
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        try {
            setContentView(R.layout.activity_main)
        } catch (e: Throwable) {
            showError(e)
        }
    }

    private fun showError(e: Throwable) {
        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(40, 40, 40, 40)

        val title = TextView(this)
        title.text = "MyJarvis Error"
        title.textSize = 22f
        title.setTextColor(Color.RED)

        val message = TextView(this)
        message.text = e.javaClass.name + "\n\n" + (e.message ?: "No message")
        message.textSize = 14f

        layout.addView(title)
        layout.addView(message)

        setContentView(layout)
    }
}
