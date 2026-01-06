package com.example.pcodpcostracker

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.content.ContextCompat

class MedicalShopForgotPasswordActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_medical_shop_forgot_password)

        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        val emailEditText = findViewById<EditText>(R.id.email_edit_text)
        val sendResetLinkButton = findViewById<Button>(R.id.send_reset_link_button)
        val backToLoginText = findViewById<TextView>(R.id.back_to_login_text)

        // Toolbar back navigation
        toolbar.setNavigationOnClickListener {
            finish()
        }

        sendResetLinkButton.isEnabled = false

        emailEditText.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                val isValid = s?.contains("@") == true && s.contains(".")
                sendResetLinkButton.isEnabled = isValid
                if (isValid) {
                    sendResetLinkButton.backgroundTintList = ContextCompat.getColorStateList(this@MedicalShopForgotPasswordActivity, R.color.pink_500)
                } else {
                    sendResetLinkButton.backgroundTintList = ContextCompat.getColorStateList(this@MedicalShopForgotPasswordActivity, R.color.grey_400)
                }
            }

            override fun afterTextChanged(s: Editable?) {}
        })

        sendResetLinkButton.setOnClickListener {
            Toast.makeText(this, "Reset link sent to your email", Toast.LENGTH_SHORT).show()
        }

        backToLoginText.setOnClickListener {
            finish()
        }
    }
}