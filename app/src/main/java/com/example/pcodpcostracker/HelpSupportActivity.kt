package com.example.pcodpcostracker

import android.content.Intent
import android.os.Bundle
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.card.MaterialCardView

class HelpSupportActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_help_support)

        setupBackButton()
        setupButtons()
    }

    private fun setupBackButton() {
        findViewById<ImageView>(R.id.btn_back).setOnClickListener {
            finish()
        }
    }

    private fun setupButtons() {
        findViewById<MaterialCardView>(R.id.btn_live_chat).setOnClickListener {
            startActivity(Intent(this, LiveChatSupportActivity::class.java))
        }

        findViewById<MaterialCardView>(R.id.btn_call_support).setOnClickListener {
            startActivity(Intent(this, CallSupportActivity::class.java))
        }

        findViewById<MaterialCardView>(R.id.btn_submit_feedback).setOnClickListener {
            val feedback = findViewById<EditText>(R.id.et_feedback).text.toString()
            if (feedback.isNotEmpty()) {
                Toast.makeText(this, "Thank you for your feedback!", Toast.LENGTH_SHORT).show()
                findViewById<EditText>(R.id.et_feedback).text.clear()
            } else {
                Toast.makeText(this, "Please enter your feedback", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
