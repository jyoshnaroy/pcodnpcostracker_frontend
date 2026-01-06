package com.example.pcodpcostracker

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

class ProfileSettingsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile_settings)

        setupBackButton()
        setupMenuItems()
        setupBottomNavigation()
    }

    private fun setupBackButton() {
        findViewById<ImageView>(R.id.btn_back).setOnClickListener {
            finish()
        }
    }

    private fun setupMenuItems() {
        // Personal Details
        findViewById<LinearLayout>(R.id.menu_personal_details).setOnClickListener {
            startActivity(Intent(this, PersonalDetailsActivity::class.java))
        }

        // Help & Support
        findViewById<LinearLayout>(R.id.menu_help_support).setOnClickListener {
            startActivity(Intent(this, HelpSupportActivity::class.java))
        }

        // Notifications
        findViewById<LinearLayout>(R.id.menu_notifications).setOnClickListener {
            startActivity(Intent(this, NotificationsActivity::class.java))
        }

        // Medical History
        findViewById<LinearLayout>(R.id.menu_medical_history).setOnClickListener {
            startActivity(Intent(this, MedicalReportsActivity::class.java))
        }

        // Privacy & Security
        findViewById<LinearLayout>(R.id.menu_privacy_security).setOnClickListener {
            startActivity(Intent(this, PrivacySecurityActivity::class.java))
        }

        // Logout
        findViewById<LinearLayout>(R.id.menu_logout).setOnClickListener {
            showLogoutConfirmation()
        }
    }

    private fun showLogoutConfirmation() {
        AlertDialog.Builder(this)
            .setTitle("Logout")
            .setMessage("Are you sure you want to logout?")
            .setPositiveButton("Yes") { _, _ ->
                // Navigate to login screen and clear the back stack
                val intent = Intent(this, CreateAccountActivity::class.java)
                intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                startActivity(intent)
                finish()
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun setupBottomNavigation() {
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottom_navigation_view)
        
        // Set profile as selected
        bottomNav.selectedItemId = R.id.navigation_profile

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
                R.id.navigation_profile -> true // Already on profile
                else -> false
            }
        }
    }
}
