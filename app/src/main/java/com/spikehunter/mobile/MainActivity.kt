package com.spikehunter.mobile

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(30, 30, 30, 30)
            setBackgroundColor(Color.rgb(15, 20, 30))
        }

        val title = TextView(this).apply {
            text = "SPIKE HUNTER"
            textSize = 30f
            setTextColor(Color.GREEN)
            gravity = Gravity.CENTER
        }

        val status = TextView(this).apply {
            text = "\nSISTEMA INICIADO\n\nEsperando datos de mercado..."
            textSize = 18f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        layout.addView(title)
        layout.addView(status)
        setContentView(layout)
    }
}
