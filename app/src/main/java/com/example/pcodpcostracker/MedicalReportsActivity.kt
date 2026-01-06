package com.example.pcodpcostracker

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.card.MaterialCardView

class MedicalReportsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_medical_reports)

        setupBackButton()
        setupUploadButton()
        setupReportCards()
        setupAiAnalysisButton()
        setupBottomNavigation()
    }

    private fun setupBackButton() {
        findViewById<ImageView>(R.id.btn_back).setOnClickListener {
            finish()
        }
    }

    private fun setupUploadButton() {
        findViewById<MaterialCardView>(R.id.btn_upload_report).setOnClickListener {
            Toast.makeText(this, "Upload Report feature coming soon", Toast.LENGTH_SHORT).show()
        }
    }

    private fun setupReportCards() {
        findViewById<MaterialCardView>(R.id.report_hormone_panel).setOnClickListener {
            Toast.makeText(this, "Viewing Hormone Panel - Oct 2025", Toast.LENGTH_SHORT).show()
        }

        findViewById<MaterialCardView>(R.id.report_ultrasound).setOnClickListener {
            Toast.makeText(this, "Viewing Ultrasound Report", Toast.LENGTH_SHORT).show()
        }

        findViewById<MaterialCardView>(R.id.report_thyroid).setOnClickListener {
            Toast.makeText(this, "Viewing Thyroid Function Test", Toast.LENGTH_SHORT).show()
        }
    }

    private fun setupAiAnalysisButton() {
        findViewById<MaterialCardView>(R.id.btn_ai_analysis).setOnClickListener {
            // Navigate to AI Chat for report analysis
            startActivity(Intent(this, AiChatActivity::class.java))
        }
    }

    private fun setupBottomNavigation() {
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottom_navigation_view)
        
        // Set reports as selected
        bottomNav.selectedItemId = R.id.navigation_reports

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
                R.id.navigation_reports -> true // Already on reports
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
