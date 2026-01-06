package com.example.pcodpcostracker

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.core.content.ContextCompat
import com.google.android.material.card.MaterialCardView

class MedicalShopPortalActivity : AppCompatActivity() {

    private lateinit var adminCard: MaterialCardView
    private lateinit var ownerCard: MaterialCardView
    private lateinit var emailEditText: EditText
    private lateinit var passwordEditText: EditText
    private lateinit var loginButton: Button
    private lateinit var emailLabel: TextView
    private lateinit var forgotPasswordText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_medical_shop_portal)

        adminCard = findViewById(R.id.admin_card)
        ownerCard = findViewById(R.id.owner_card)
        emailEditText = findViewById(R.id.email_edit_text)
        passwordEditText = findViewById(R.id.password_edit_text)
        loginButton = findViewById(R.id.login_button)
        emailLabel = findViewById(R.id.email_label)
        forgotPasswordText = findViewById(R.id.forgot_password_text)

        // Set Admin as default selected role
        selectRole(true)

        adminCard.setOnClickListener {
            selectRole(true)
        }

        ownerCard.setOnClickListener {
            selectRole(false)
        }

        forgotPasswordText.setOnClickListener {
            startActivity(Intent(this, MedicalShopForgotPasswordActivity::class.java))
        }

        loginButton.setOnClickListener {
            if (emailEditText.text.isNotEmpty() && passwordEditText.text.isNotEmpty()) {
                startActivity(Intent(this, AdminDashboardActivity::class.java))
            } else {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun selectRole(isAdmin: Boolean) {
        if (isAdmin) {
            // Admin selected
            adminCard.setCardBackgroundColor(ContextCompat.getColor(this, R.color.pink_100))
            ownerCard.setCardBackgroundColor(ContextCompat.getColor(this, R.color.white))
            loginButton.text = "Login as Admin"
            emailLabel.text = "Admin Email"
            emailEditText.hint = "Enter admin email"
            emailEditText.setText("")
            passwordEditText.setText("")
        } else {
            // Owner selected
            ownerCard.setCardBackgroundColor(ContextCompat.getColor(this, R.color.pink_100))
            adminCard.setCardBackgroundColor(ContextCompat.getColor(this, R.color.white))
            loginButton.text = "Login as Owner"
            emailLabel.text = "Owner Email"
            emailEditText.hint = "Enter owner email"
            emailEditText.setText("")
            passwordEditText.setText("")
        }
    }
}