package com.example.cura

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class HealthTipsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_health_tips)

        // Find the Back button by its ID
        val btnBack = findViewById<Button>(R.id.btnBack)

        // When clicked, go back to Landing Page
        btnBack.setOnClickListener {
            finish() // closes this activity and returns to Landing Page
        }
    }
}
