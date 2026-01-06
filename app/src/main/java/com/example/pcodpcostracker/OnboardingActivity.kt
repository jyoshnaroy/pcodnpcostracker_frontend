package com.example.pcodpcostracker

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button

class OnboardingActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_onboarding)

        val getStartedButton = findViewById<Button>(R.id.get_started_button)
        getStartedButton.setOnClickListener {
            startActivity(Intent(this, CreateAccountActivity::class.java))
        }

        val adminPortalButton = findViewById<Button>(R.id.admin_portal_button)
        adminPortalButton.setOnClickListener {
            startActivity(Intent(this, MedicalShopPortalActivity::class.java))
        }
    }
}