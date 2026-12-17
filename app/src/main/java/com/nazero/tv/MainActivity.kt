
package com.nazero.tv

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*
import android.graphics.Typeface

class MainActivity : Activity() {

    private val orange = Color.rgb(255, 145, 45)
    private val dark = Color.rgb(12, 20, 38)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(24, 32, 24, 24)
        layout.setBackgroundColor(dark)

        val title = TextView(this)
        title.text = "NAZERO TV"
        title.textSize = 30f
        title.setTextColor(orange)
        title.typeface = Typeface.DEFAULT_BOLD
        title.gravity = Gravity.CENTER
        layout.addView(title)

        val subtitle = TextView(this)
        subtitle.text = "Your entertainment, your way"
        subtitle.textSize = 14f
        subtitle.setTextColor(Color.LTGRAY)
        subtitle.gravity = Gravity.CENTER
        layout.addView(subtitle)

        val input = EditText(this)
        input.hint = "Enter your M3U playlist URL"
        input.setHintTextColor(Color.GRAY)
        input.setTextColor(Color.WHITE)
        input.setSingleLine(true)
        layout.addView(input)

        val loadButton = Button(this)
        loadButton.text = "ADD PLAYLIST"
        loadButton.setTextColor(Color.WHITE)
        loadButton.setBackgroundColor(orange)
        layout.addView(loadButton)

        val channels = TextView(this)
        channels.text = "\nLIVE TV\n\nMOVIES\n\nSERIES\n\nFAVORITES\n\nSETTINGS"
        channels.textSize = 19f
        channels.setTextColor(Color.WHITE)
        channels.setPadding(12, 24, 12, 12)
        layout.addView(channels)

        loadButton.setOnClickListener {
            val url = input.text.toString().trim()
            if (url.isEmpty()) {
                Toast.makeText(this, "Please enter a playlist URL", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Playlist address saved for setup", Toast.LENGTH_LONG).show()
            }
        }

        setContentView(layout)
    }
}
