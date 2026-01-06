package com.example.pcodpcostracker

import android.os.Bundle
import android.widget.ImageView
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DailyTasksActivity : AppCompatActivity() {

    private var completedTasks = 2
    private val totalTasks = 4

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_daily_tasks)

        setupBackButton()
        setupTaskClickListeners()
        updateProgress()
    }

    private fun setupBackButton() {
        findViewById<ImageView>(R.id.btn_back).setOnClickListener {
            finish()
        }
    }

    private fun setupTaskClickListeners() {
        // Morning Medication
        findViewById<ImageView>(R.id.check_morning_med).setOnClickListener {
            toggleTask(it as ImageView)
        }

        // Track Symptoms
        findViewById<ImageView>(R.id.check_track_symptoms).setOnClickListener {
            toggleTask(it as ImageView)
        }

        // Evening Medication
        findViewById<ImageView>(R.id.check_evening_med).setOnClickListener {
            toggleTask(it as ImageView)
        }

        // Log Food Intake
        findViewById<ImageView>(R.id.check_log_food).setOnClickListener {
            toggleTask(it as ImageView)
        }
    }

    private fun toggleTask(imageView: ImageView) {
        val isCompleted = imageView.tag == "completed"

        if (isCompleted) {
            imageView.setImageResource(R.drawable.ic_circle_unchecked)
            imageView.tag = "uncompleted"
            completedTasks--
        } else {
            imageView.setImageResource(R.drawable.ic_check_circle_green)
            imageView.tag = "completed"
            completedTasks++
        }

        updateProgress()
    }

    private fun updateProgress() {
        findViewById<TextView>(R.id.tv_progress_text).text = "$completedTasks of $totalTasks completed"
        findViewById<ProgressBar>(R.id.progress_bar).progress = completedTasks
    }
}
