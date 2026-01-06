package com.example.pcodpcostracker

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class PeriodCalendarActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_period_calendar)

        setupBackButton()
        setupLogPeriodButton()
    }

    private fun setupBackButton() {
        findViewById<ImageView>(R.id.btn_back).setOnClickListener {
            finish()
        }
    }

    private fun setupLogPeriodButton() {
        findViewById<Button>(R.id.btn_log_period).setOnClickListener {
            startActivity(Intent(this, LogPeriodActivity::class.java))
        }
    }
}
