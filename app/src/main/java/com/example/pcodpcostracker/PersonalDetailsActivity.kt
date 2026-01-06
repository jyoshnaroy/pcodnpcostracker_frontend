package com.example.pcodpcostracker

import android.os.Bundle
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.card.MaterialCardView

class PersonalDetailsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_personal_details)

        setupBackButton()
        setupSaveButton()
        loadUserData()
    }

    private fun setupBackButton() {
        findViewById<ImageView>(R.id.btn_back).setOnClickListener {
            finish()
        }
    }

    private fun setupSaveButton() {
        findViewById<MaterialCardView>(R.id.btn_save_changes).setOnClickListener {
            saveUserData()
        }
    }

    private fun loadUserData() {
        // Pre-fill with sample data
        findViewById<EditText>(R.id.et_full_name).setText("Sarah Johnson")
        findViewById<EditText>(R.id.et_email).setText("sarah.j@email.com")
        findViewById<EditText>(R.id.et_phone).setText("+91 98765 43210")
        findViewById<EditText>(R.id.et_age).setText("29")
    }

    private fun saveUserData() {
        val name = findViewById<EditText>(R.id.et_full_name).text.toString()
        val email = findViewById<EditText>(R.id.et_email).text.toString()
        val phone = findViewById<EditText>(R.id.et_phone).text.toString()
        
        if (name.isNotEmpty() && email.isNotEmpty()) {
            Toast.makeText(this, "Changes saved successfully!", Toast.LENGTH_SHORT).show()
            finish()
        } else {
            Toast.makeText(this, "Please fill in required fields", Toast.LENGTH_SHORT).show()
        }
    }
}
