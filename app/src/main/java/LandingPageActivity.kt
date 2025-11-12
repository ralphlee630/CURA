package com.example.cura

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class LandingPageActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_landing_page)

        // Link your buttons
        val btnHealthTips = findViewById<Button>(R.id.btnHealthTips)
        val btnCheckSymptoms = findViewById<Button>(R.id.btnCheckSymptoms)
        val btnSOS = findViewById<Button>(R.id.btnSOS)

        // 🥦 Health Tips — Opens the Health Tips Activity
        btnHealthTips.setOnClickListener {
            val intent = Intent(this, HealthTipsActivity::class.java)
            startActivity(intent)
        }

        // 💬 Check Symptoms — Opens the Chat Activity
        btnCheckSymptoms.setOnClickListener {
            val intent = Intent(this, ChatActivity::class.java)
            startActivity(intent)
        }

        // 🚨 Emergency SOS — Opens the SOS Activity
        btnSOS.setOnClickListener {
            val intent = Intent(this, SOSActivity::class.java)
            startActivity(intent)
        }
    }
}
