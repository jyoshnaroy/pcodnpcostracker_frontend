package com.example.pcodpcostracker

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.pcodpcostracker.databinding.ActivityPaymentMethodBinding

class PaymentMethodActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPaymentMethodBinding
    private var selectedMethod: String = "PhonePe UPI"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPaymentMethodBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        setupPaymentOptions()
    }

    private fun setupToolbar() {
        binding.btnBack.setOnClickListener {
            finish()
        }
    }

    private fun setupPaymentOptions() {
        // PhonePe
        binding.optionPhonepe.setOnClickListener {
            selectPaymentMethod("PhonePe UPI")
        }
        binding.radioPhonepe.setOnClickListener {
            selectPaymentMethod("PhonePe UPI")
        }

        // Google Pay
        binding.optionGooglepay.setOnClickListener {
            selectPaymentMethod("Google Pay")
        }
        binding.radioGooglepay.setOnClickListener {
            selectPaymentMethod("Google Pay")
        }

        // Card
        binding.optionCard.setOnClickListener {
            selectPaymentMethod("Credit/Debit Card")
        }
        binding.radioCard.setOnClickListener {
            selectPaymentMethod("Credit/Debit Card")
        }

        // Cash on Delivery
        binding.optionCod.setOnClickListener {
            selectPaymentMethod("Cash on Delivery")
        }
        binding.radioCod.setOnClickListener {
            selectPaymentMethod("Cash on Delivery")
        }

        // Set default selection
        binding.radioPhonepe.isChecked = true
    }

    private fun selectPaymentMethod(method: String) {
        selectedMethod = method

        // Clear all selections
        binding.radioPhonepe.isChecked = false
        binding.radioGooglepay.isChecked = false
        binding.radioCard.isChecked = false
        binding.radioCod.isChecked = false

        // Set the selected one
        when (method) {
            "PhonePe UPI" -> binding.radioPhonepe.isChecked = true
            "Google Pay" -> binding.radioGooglepay.isChecked = true
            "Credit/Debit Card" -> binding.radioCard.isChecked = true
            "Cash on Delivery" -> binding.radioCod.isChecked = true
        }

        // Return result to ShoppingCartActivity
        val resultIntent = Intent().apply {
            putExtra("SELECTED_METHOD", method)
        }
        setResult(RESULT_OK, resultIntent)
        finish()
    }
}
