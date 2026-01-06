package com.example.pcodpcostracker

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.pcodpcostracker.databinding.ActivityAddAddressBinding

class AddAddressActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddAddressBinding
    private var selectedAddressType = "Home"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddAddressBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        setupAddressTypeButtons()
        setupConfirmButton()
    }

    private fun setupToolbar() {
        binding.btnBack.setOnClickListener {
            finish()
        }
    }

    private fun setupAddressTypeButtons() {
        binding.btnHome.setOnClickListener {
            selectAddressType("Home")
        }
        binding.btnOffice.setOnClickListener {
            selectAddressType("Office")
        }
        binding.btnOthers.setOnClickListener {
            selectAddressType("Others")
        }
    }

    private fun selectAddressType(type: String) {
        selectedAddressType = type
        
        // Reset all buttons to default style
        binding.btnHome.setCardBackgroundColor(getColor(R.color.white))
        binding.btnHome.strokeColor = getColor(R.color.grey_300)
        
        binding.btnOffice.setCardBackgroundColor(getColor(R.color.white))
        binding.btnOffice.strokeColor = getColor(R.color.grey_300)
        
        binding.btnOthers.setCardBackgroundColor(getColor(R.color.white))
        binding.btnOthers.strokeColor = getColor(R.color.grey_300)

        // Highlight selected button
        val selectedColor = android.graphics.Color.parseColor("#E8F5E9")
        val strokeColor = android.graphics.Color.parseColor("#1B5E20")
        
        when (type) {
            "Home" -> {
                binding.btnHome.setCardBackgroundColor(selectedColor)
                binding.btnHome.strokeColor = strokeColor
            }
            "Office" -> {
                binding.btnOffice.setCardBackgroundColor(selectedColor)
                binding.btnOffice.strokeColor = strokeColor
            }
            "Others" -> {
                binding.btnOthers.setCardBackgroundColor(selectedColor)
                binding.btnOthers.strokeColor = strokeColor
            }
        }
    }

    private fun setupConfirmButton() {
        binding.btnConfirm.setOnClickListener {
            val flatNumber = binding.etFlatNumber.text.toString().trim()
            val street = binding.etStreet.text.toString().trim()
            val landmark = binding.etLandmark.text.toString().trim()
            val pincode = binding.tvPincode.text.toString()

            // Build the full address string
            val addressParts = mutableListOf<String>()
            if (flatNumber.isNotEmpty()) addressParts.add(flatNumber)
            if (street.isNotEmpty()) addressParts.add(street)
            if (landmark.isNotEmpty()) addressParts.add(landmark)
            addressParts.add(pincode)

            val fullAddress = addressParts.joinToString(", ")

            // Return result
            val resultIntent = Intent().apply {
                putExtra("ADDRESS", fullAddress)
                putExtra("ADDRESS_TYPE", selectedAddressType)
            }
            setResult(RESULT_OK, resultIntent)
            finish()
        }
    }
}
