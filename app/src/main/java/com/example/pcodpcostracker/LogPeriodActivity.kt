package com.example.pcodpcostracker

import android.app.DatePickerDialog
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView
import java.text.SimpleDateFormat
import java.util.*

class LogPeriodActivity : AppCompatActivity() {

    private var selectedFlowIntensity = ""
    private val selectedSymptoms = mutableSetOf<String>()
    private val dateFormat = SimpleDateFormat("MMM dd, yyyy", Locale.getDefault())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_log_period)

        setupBackButton()
        setupDatePickers()
        setupFlowIntensityButtons()
        setupSymptomButtons()
        setupSaveButton()
        setupBottomNavigation()
    }

    private fun setupBackButton() {
        findViewById<ImageView>(R.id.btn_back).setOnClickListener {
            finish()
        }
    }

    private fun setupDatePickers() {
        val etStartDate = findViewById<EditText>(R.id.et_start_date)
        val etEndDate = findViewById<EditText>(R.id.et_end_date)
        val calendar = Calendar.getInstance()

        etStartDate.setOnClickListener {
            DatePickerDialog(
                this,
                { _, year, month, day ->
                    calendar.set(year, month, day)
                    etStartDate.setText(dateFormat.format(calendar.time))
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
            ).show()
        }

        etEndDate.setOnClickListener {
            DatePickerDialog(
                this,
                { _, year, month, day ->
                    calendar.set(year, month, day)
                    etEndDate.setText(dateFormat.format(calendar.time))
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
            ).show()
        }
    }

    private fun setupFlowIntensityButtons() {
        val btnLight = findViewById<TextView>(R.id.btn_flow_light)
        val btnMedium = findViewById<TextView>(R.id.btn_flow_medium)
        val btnHeavy = findViewById<TextView>(R.id.btn_flow_heavy)

        val buttons = listOf(btnLight, btnMedium, btnHeavy)

        fun selectFlow(selected: TextView, flowName: String) {
            buttons.forEach { btn ->
                btn.isSelected = btn == selected
                btn.setTextColor(if (btn == selected) 0xFFFFFFFF.toInt() else 0xFFE91E63.toInt())
            }
            selectedFlowIntensity = flowName
        }

        btnLight.setOnClickListener { selectFlow(btnLight, "Light") }
        btnMedium.setOnClickListener { selectFlow(btnMedium, "Medium") }
        btnHeavy.setOnClickListener { selectFlow(btnHeavy, "Heavy") }
    }

    private fun setupSymptomButtons() {
        val symptomViews = mapOf(
            R.id.symptom_cramps to "Cramps",
            R.id.symptom_back_pain to "Back Pain",
            R.id.symptom_headache to "Headache",
            R.id.symptom_fatigue to "Fatigue",
            R.id.symptom_bloating to "Bloating",
            R.id.symptom_mood_swings to "Mood Swings"
        )

        symptomViews.forEach { (viewId, symptomName) ->
            val view = findViewById<TextView>(viewId)
            view.setOnClickListener {
                if (selectedSymptoms.contains(symptomName)) {
                    selectedSymptoms.remove(symptomName)
                    view.isSelected = false
                } else {
                    selectedSymptoms.add(symptomName)
                    view.isSelected = true
                }
            }
        }
    }

    private fun setupSaveButton() {
        findViewById<Button>(R.id.btn_save_period).setOnClickListener {
            val startDate = findViewById<EditText>(R.id.et_start_date).text.toString()
            val endDate = findViewById<EditText>(R.id.et_end_date).text.toString()
            val notes = findViewById<EditText>(R.id.et_notes).text.toString()

            if (startDate.isEmpty()) {
                Toast.makeText(this, "Please select a start date", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // TODO: Save to database
            val message = "Period logged!\nStart: $startDate\nFlow: $selectedFlowIntensity\nSymptoms: ${selectedSymptoms.joinToString(", ")}"
            Toast.makeText(this, message, Toast.LENGTH_LONG).show()

            finish()
        }
    }

    private fun setupBottomNavigation() {
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottom_navigation_view)
        bottomNav.selectedItemId = R.id.navigation_cycle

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
                R.id.navigation_reports -> true
                R.id.navigation_profile -> true
                else -> false
            }
        }
    }
}
