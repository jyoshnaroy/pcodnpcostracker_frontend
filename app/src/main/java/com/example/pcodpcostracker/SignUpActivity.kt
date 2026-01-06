package com.example.pcodpcostracker

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.example.pcodpcostracker.databinding.ActivitySignUpBinding

class SignUpActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySignUpBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySignUpBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.toolbar.setNavigationOnClickListener {
            finish()
        }

        binding.createAccountButton.setOnClickListener {
            if (validateForm()) {
                showSavePasswordDialog()
            }
        }

        binding.loginText.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
        }
    }

    private fun validateForm(): Boolean {
        val fullName = binding.fullNameEditText.text.toString().trim()
        val email = binding.emailEditText.text.toString().trim()
        val password = binding.passwordEditText.text.toString().trim()
        val phone = binding.phoneEditText.text.toString().trim()

        if (fullName.isEmpty()) {
            binding.fullNameEditText.error = "Full name is required"
            binding.fullNameEditText.requestFocus()
            return false
        }

        if (email.isEmpty()) {
            binding.emailEditText.error = "Email is required"
            binding.emailEditText.requestFocus()
            return false
        }

        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            binding.emailEditText.error = "Please enter a valid email"
            binding.emailEditText.requestFocus()
            return false
        }

        if (password.isEmpty()) {
            binding.passwordEditText.error = "Password is required"
            binding.passwordEditText.requestFocus()
            return false
        }

        if (password.length < 6) {
            binding.passwordEditText.error = "Password must be at least 6 characters"
            binding.passwordEditText.requestFocus()
            return false
        }

        if (phone.isEmpty()) {
            binding.phoneEditText.error = "Phone number is required"
            binding.phoneEditText.requestFocus()
            return false
        }

        if (phone.length < 10) {
            binding.phoneEditText.error = "Please enter a valid phone number"
            binding.phoneEditText.requestFocus()
            return false
        }

        return true
    }

    private fun showSavePasswordDialog() {
        val email = binding.emailEditText.text.toString().trim()

        AlertDialog.Builder(this)
            .setTitle("Save your password?")
            .setMessage("Your password will autofill the next time and will be saved to your account.\n\nUsername: $email")
            .setPositiveButton("Save") { _, _ ->
                navigateToDashboard()
            }
            .setNegativeButton("Not now") { _, _ ->
                navigateToDashboard()
            }
            .setCancelable(false)
            .show()
    }

    private fun navigateToDashboard() {
        Toast.makeText(this, "Account created successfully!", Toast.LENGTH_SHORT).show()
        val intent = Intent(this, DashboardActivity::class.java)
        startActivity(intent)
        finishAffinity()
    }
}