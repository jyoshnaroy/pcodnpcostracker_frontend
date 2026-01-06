package com.example.pcodpcostracker

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.pcodpcostracker.databinding.ActivityOrderConfirmationBinding
import kotlin.random.Random

class OrderConfirmationActivity : AppCompatActivity() {

    private lateinit var binding: ActivityOrderConfirmationBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityOrderConfirmationBinding.inflate(layoutInflater)
        setContentView(binding.root)

        loadOrderDetails()
        setupClickListeners()
    }

    private fun loadOrderDetails() {
        // Get order details from intent
        val itemCount = intent.getIntExtra("ITEM_COUNT", 2)
        val totalAmount = intent.getIntExtra("TOTAL_AMOUNT", 290)

        // Generate random order ID
        val orderId = "#MED${Random.nextInt(10000, 99999)}"

        // Set order details
        binding.tvOrderId.text = orderId
        binding.tvItemCount.text = "$itemCount medicine(s)"
        binding.tvTotalAmount.text = "₹$totalAmount"
        binding.tvDeliveryAddress.text = "123 Park Street\nMumbai, 400001"
        binding.tvExpectedDelivery.text = "2-3 business days"
        binding.tvPaymentMethod.text = "Payment: Cash on Delivery"
    }

    private fun setupClickListeners() {
        binding.btnBackToDashboard.setOnClickListener {
            val intent = Intent(this, DashboardActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
            startActivity(intent)
            finish()
        }

        binding.btnContinueShopping.setOnClickListener {
            val intent = Intent(this, MedicineShopActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}
