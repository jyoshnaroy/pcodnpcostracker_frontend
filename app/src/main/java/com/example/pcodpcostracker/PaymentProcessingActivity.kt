package com.example.pcodpcostracker

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity
import com.example.pcodpcostracker.databinding.ActivityPaymentProcessingBinding

class PaymentProcessingActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPaymentProcessingBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPaymentProcessingBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val paymentMethod = intent.getStringExtra("PAYMENT_METHOD") ?: "PhonePe UPI"
        val totalAmount = intent.getIntExtra("TOTAL_AMOUNT", 0)
        val itemCount = intent.getIntExtra("ITEM_COUNT", 0)

        binding.tvPaymentMethod.text = "via $paymentMethod"
        binding.tvAmount.text = "₹$totalAmount"

        // Simulate payment processing (3 seconds delay)
        Handler(Looper.getMainLooper()).postDelayed({
            // Clear the cart
            CartManager.clearCart()

            // Navigate to Order Confirmation
            val intent = Intent(this, OrderConfirmationActivity::class.java).apply {
                putExtra("ITEM_COUNT", itemCount)
                putExtra("TOTAL_AMOUNT", totalAmount)
                putExtra("PAYMENT_METHOD", paymentMethod)
            }
            startActivity(intent)
            finish()
        }, 3000)
    }

    // Prevent back press during payment
    @Deprecated("Deprecated in Java")
    override fun onBackPressed() {
        // Do nothing - prevent back during payment
    }
}
