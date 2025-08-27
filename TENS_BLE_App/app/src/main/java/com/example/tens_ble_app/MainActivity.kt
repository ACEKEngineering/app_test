package com.example.tens_ble_app

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main) // finds UI in xml

        // looks for UI in xml
        val btnConnect: Button = findViewById(R.id.btnConnect)
        val btnLow: Button = findViewById(R.id.btnLow)
        val btnMedium: Button = findViewById(R.id.btnMedium)
        val btnHigh: Button = findViewById(R.id.btnHigh)
        val statusText: TextView = findViewById(R.id.statusText)
        val batteryText: TextView = findViewById(R.id.batteryText)

        // Fake battery percent for now
        var batteryLevel = 100  // Start with full battery
        batteryText.text = "Battery: $batteryLevel%"

        // buttons for low, medium, and high intensity
        btnConnect.setOnClickListener {
            statusText.text = "No device available to connect."
        }

        btnLow.setOnClickListener {
            statusText.text = "Low Intensity Selected"
        }

        btnMedium.setOnClickListener {
            statusText.text = "Medium Intensity Selected"
        }

        btnHigh.setOnClickListener {
            statusText.text = "High Intensity Selected"
        }
    }
}
