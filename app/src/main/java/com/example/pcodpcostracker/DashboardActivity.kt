package com.example.pcodpcostracker

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.card.MaterialCardView

class DashboardActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        // Navigate to Profile & Settings when menu icon is clicked
        findViewById<ImageView>(R.id.menu_icon).setOnClickListener {
            startActivity(Intent(this, ProfileSettingsActivity::class.java))
        }

        // Navigate to Track Symptoms when Symptoms card is clicked
        findViewById<MaterialCardView>(R.id.card_symptoms).setOnClickListener {
            startActivity(Intent(this, TrackSymptomsActivity::class.java))
        }

        // Navigate to AI Chat when AI Chat card is clicked
        findViewById<MaterialCardView>(R.id.card_ai_chat).setOnClickListener {
            startActivity(Intent(this, AiChatActivity::class.java))
        }

        // Navigate to Medicine Shop when Buy Medicines card is clicked
        findViewById<MaterialCardView>(R.id.card_buy_medicines).setOnClickListener {
            startActivity(Intent(this, MedicineShopActivity::class.java))
        }

        // Navigate to Daily Tasks when View All is clicked
        findViewById<TextView>(R.id.tv_view_all_tasks).setOnClickListener {
            startActivity(Intent(this, DailyTasksActivity::class.java))
        }

        // Navigate to Diet & Nutrition when Diet card is clicked
        findViewById<MaterialCardView>(R.id.card_diet).setOnClickListener {
            startActivity(Intent(this, DietNutritionActivity::class.java))
        }

        setupBottomNavigation()
    }

    private fun setupBottomNavigation() {
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottom_navigation_view)
        
        // Set home as selected
        bottomNav.selectedItemId = R.id.navigation_home

        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.navigation_home -> true // Already on home
                R.id.navigation_cycle -> {
                    startActivity(Intent(this, CycleTrackerActivity::class.java))
                    true
                }
                R.id.navigation_ai_chat -> {
                    startActivity(Intent(this, AiChatActivity::class.java))
                    true
                }
                R.id.navigation_reports -> {
                    startActivity(Intent(this, MedicalReportsActivity::class.java))
                    true
                }
                R.id.navigation_profile -> {
                    startActivity(Intent(this, ProfileSettingsActivity::class.java))
                    true
                }
                else -> false
            }
        }
    }
}
