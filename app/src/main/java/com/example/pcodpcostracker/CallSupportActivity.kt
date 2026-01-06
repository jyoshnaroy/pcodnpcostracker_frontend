package com.example.pcodpcostracker

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class CallSupportActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_call_support)

        setupBackButton()
        setupCallButtons()
    }

    private fun setupBackButton() {
        findViewById<ImageView>(R.id.btn_back).setOnClickListener {
            finish()
        }
    }

    private fun setupCallButtons() {
        findViewById<ImageView>(R.id.btn_call_general).setOnClickListener {
            makePhoneCall("+9118001234567")
        }

        findViewById<ImageView>(R.id.btn_call_medical).setOnClickListener {
            makePhoneCall("+9118002345678")
        }

        findViewById<ImageView>(R.id.btn_call_technical).setOnClickListener {
            makePhoneCall("+9118003456789")
        }

        findViewById<ImageView>(R.id.btn_call_emergency).setOnClickListener {
            makePhoneCall("+9118009876543")
        }
    }

    private fun makePhoneCall(phoneNumber: String) {
        try {
            val callIntent = Intent(Intent.ACTION_DIAL)
            callIntent.data = Uri.parse("tel:$phoneNumber")
            startActivity(callIntent)
        } catch (e: Exception) {
            Toast.makeText(this, "Unable to make call", Toast.LENGTH_SHORT).show()
        }
    }
}
