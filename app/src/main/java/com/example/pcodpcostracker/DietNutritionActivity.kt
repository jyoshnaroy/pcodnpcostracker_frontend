package com.example.pcodpcostracker

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.card.MaterialCardView

class DietNutritionActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_diet_nutrition)

        // Back button
        findViewById<ImageView>(R.id.btn_back).setOnClickListener {
            finish()
        }

        // Meal Plan button - navigate to Meal Plan & Tracker
        findViewById<MaterialCardView>(R.id.card_meal_plan).setOnClickListener {
            startActivity(Intent(this, MealPlanTrackerActivity::class.java))
        }

        setupBottomNavigation()
    }

    private fun setupBottomNavigation() {
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottom_navigation_view)
        
        // Home should be highlighted as we're coming from there
        bottomNav.selectedItemId = R.id.navigation_home

        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.navigation_home -> {
                    startActivity(Intent(this, DashboardActivity::class.java))
                    finish()
                    true
                }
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