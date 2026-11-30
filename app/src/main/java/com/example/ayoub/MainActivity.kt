package com.example.ayoub

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.content.Intent
import android.widget.Button

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnIrLab1 = findViewById<Button>(R.id.btnIrLab1)
        val btnIrLab2 = findViewById<Button>(R.id.btnIrLab2)

        // Lanzo cada laboratorio en su propia Activity para aislar sus pilas de retroceso
        btnIrLab1.setOnClickListener {
            startActivity(Intent(this, ConsejoActivity::class.java))
        }

        btnIrLab2.setOnClickListener {
            startActivity(Intent(this, AtlasActivity::class.java))
        }
    }
}