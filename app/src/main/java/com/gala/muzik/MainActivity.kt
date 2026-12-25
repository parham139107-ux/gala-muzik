package com.gala.muzik

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val tv = TextView(this).apply {
            text = "Gala Müzik"
            textSize = 28f
            setPadding(48, 96, 48, 48)
        }
        setContentView(tv)
    }
}
