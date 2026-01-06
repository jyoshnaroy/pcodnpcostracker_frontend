package com.example.pcodpcostracker

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

class TrackSymptomsActivity : AppCompatActivity() {

    private val selectedSymptoms = mutableSetOf<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_track_symptoms)

        setupBackButton()
        setupSymptomButtons()
        setupSaveButton()
        setupViewHistoryButton()
        setupBottomNavigation()
    }

    private fun setupViewHistoryButton() {
        findViewById<LinearLayout>(R.id.btn_view_history).setOnClickListener {
            startActivity(Intent(this, SymptomHistoryActivity::class.java))
        }
    }

    private fun setupBackButton() {
        findViewById<ImageView>(R.id.btn_back).setOnClickListener {
            finish()
        }
    }

    private fun setupSymptomButtons() {
        val symptomViews = mapOf(
            R.id.symptom_acne to "Acne",
            R.id.symptom_hair_fall to "Hair Fall",
            R.id.symptom_weight_gain to "Weight Gain",
            R.id.symptom_mood_swings to "Mood Swings",
            R.id.symptom_fatigue to "Fatigue",
            R.id.symptom_cramps to "Cramps",
            R.id.symptom_bloating to "Bloating",
            R.id.symptom_headache to "Headache",
            R.id.symptom_irregular_period to "Irregular Period",
            R.id.symptom_anxiety to "Anxiety"
        )

        symptomViews.forEach { (viewId, symptomName) ->
            val symptomView = findViewById<LinearLayout>(viewId)
            symptomView.setOnClickListener {
                toggleSymptom(symptomView, symptomName)
            }
        }
    }

    private fun toggleSymptom(view: View, symptomName: String) {
        if (selectedSymptoms.contains(symptomName)) {
            selectedSymptoms.remove(symptomName)
            view.isSelected = false
        } else {
            selectedSymptoms.add(symptomName)
            view.isSelected = true
        }
    }

    private fun setupSaveButton() {
        findViewById<Button>(R.id.btn_save_symptoms).setOnClickListener {
            val notes = findViewById<EditText>(R.id.et_additional_notes).text.toString()
            
            if (selectedSymptoms.isEmpty()) {
                Toast.makeText(this, "Please select at least one symptom", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // TODO: Save symptoms to backend/database
            val symptomsList = selectedSymptoms.joinToString(", ")
            Toast.makeText(this, "Symptoms saved: $symptomsList", Toast.LENGTH_LONG).show()
            
            // Clear selection after save
            selectedSymptoms.clear()
            resetSymptomViews()
            findViewById<EditText>(R.id.et_additional_notes).text.clear()
        }
    }

    private fun resetSymptomViews() {
        val symptomIds = listOf(
            R.id.symptom_acne,
            R.id.symptom_hair_fall,
            R.id.symptom_weight_gain,
            R.id.symptom_mood_swings,
            R.id.symptom_fatigue,
            R.id.symptom_cramps,
            R.id.symptom_bloating,
            R.id.symptom_headache,
            R.id.symptom_irregular_period,
            R.id.symptom_anxiety
        )
        symptomIds.forEach { id ->
            findViewById<LinearLayout>(id).isSelected = false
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
                    // TODO: Navigate to Reports activity
                    true
                }
                R.id.navigation_profile -> {
                    // TODO: Navigate to Profile activity
                    true
                }
                else -> false
            }
        }
    }
}
