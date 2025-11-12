package com.example.cura

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class SOSActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sos)

        val btnCallNow = findViewById<Button>(R.id.btnCallNow)
        val btnBackSOS = findViewById<Button>(R.id.btnBackSOS)

        // Call 911
        btnCallNow.setOnClickListener {
            val intent = Intent(Intent.ACTION_DIAL)
            intent.data = Uri.parse("tel:911")
            startActivity(intent)
        }

        // Back button → return to Landing Page
        btnBackSOS.setOnClickListener {
            finish()  // Closes current screen and goes back
        }
    }
}
