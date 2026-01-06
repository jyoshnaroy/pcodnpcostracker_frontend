package com.example.pcodpcostracker

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

class SymptomHistoryActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_symptom_history)

        setupBackButton()
        setupBottomNavigation()
    }

    private fun setupBackButton() {
        findViewById<ImageView>(R.id.btn_back).setOnClickListener {
            finish()
        }
    }

    private fun setupBottomNavigation() {
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottom_navigation_view)

        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.navigation_home -> {
                    startActivity(Intent(this, DashboardActivity::class.java))
                    finish()
                    true
                }
                R.id.navigation_cycle -> {
                    startActivity(Intent(this, CycleTrackerActivity::class.java))
                    finish()
                    true
                }
                R.id.navigation_ai_chat -> {
                    startActivity(Intent(this, AiChatActivity::class.java))
                    finish()
                    true
                }
                R.id.navigation_reports -> {
                    startActivity(Intent(this, MedicalReportsActivity::class.java))
                    finish()
                    true
                }
                R.id.navigation_profile -> {
                    startActivity(Intent(this, ProfileSettingsActivity::class.java))
                    finish()
                    true
                }
                else -> false
            }
        }
    }
}
