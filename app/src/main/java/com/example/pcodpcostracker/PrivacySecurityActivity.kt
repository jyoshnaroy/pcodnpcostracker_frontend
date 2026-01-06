package com.example.pcodpcostracker

import android.os.Bundle
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.card.MaterialCardView
import com.google.android.material.switchmaterial.SwitchMaterial

class PrivacySecurityActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_privacy_security)

        setupBackButton()
        setupPasswordUpdate()
        setup2FAToggle()
    }

    private fun setupBackButton() {
        findViewById<ImageView>(R.id.btn_back).setOnClickListener {
            finish()
        }
    }

    private fun setupPasswordUpdate() {
        findViewById<MaterialCardView>(R.id.btn_update_password).setOnClickListener {
            val currentPassword = findViewById<EditText>(R.id.et_current_password).text.toString()
            val newPassword = findViewById<EditText>(R.id.et_new_password).text.toString()
            val confirmPassword = findViewById<EditText>(R.id.et_confirm_password).text.toString()

            when {
                currentPassword.isEmpty() -> {
                    Toast.makeText(this, "Please enter current password", Toast.LENGTH_SHORT).show()
                }
                newPassword.isEmpty() -> {
                    Toast.makeText(this, "Please enter new password", Toast.LENGTH_SHORT).show()
                }
                newPassword.length < 6 -> {
                    Toast.makeText(this, "Password must be at least 6 characters", Toast.LENGTH_SHORT).show()
                }
                newPassword != confirmPassword -> {
                    Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show()
                }
                else -> {
                    Toast.makeText(this, "Password updated successfully!", Toast.LENGTH_SHORT).show()
                    // Clear fields
                    findViewById<EditText>(R.id.et_current_password).text.clear()
                    findViewById<EditText>(R.id.et_new_password).text.clear()
                    findViewById<EditText>(R.id.et_confirm_password).text.clear()
                }
            }
        }
    }

    private fun setup2FAToggle() {
        val switch2FA = findViewById<SwitchMaterial>(R.id.switch_2fa)
        switch2FA.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                Toast.makeText(this, "Two-Factor Authentication enabled", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Two-Factor Authentication disabled", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
