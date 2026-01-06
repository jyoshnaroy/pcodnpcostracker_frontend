package com.example.pcodpcostracker

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.pcodpcostracker.databinding.ActivityShoppingCartBinding

class ShoppingCartActivity : AppCompatActivity() {

    private lateinit var binding: ActivityShoppingCartBinding
    private lateinit var cartAdapter: CartAdapter
    private var selectedPaymentMethod = "PhonePe UPI"

    // Activity Result for Payment Method selection
    private val paymentMethodLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == RESULT_OK) {
            result.data?.getStringExtra("SELECTED_METHOD")?.let { method ->
                selectedPaymentMethod = method
                updatePaymentMethodDisplay()
            }
        }
    }

    // Activity Result for Address selection
    private val addressLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == RESULT_OK) {
            result.data?.let { data ->
                val address = data.getStringExtra("ADDRESS") ?: ""
                if (address.isNotEmpty()) {
                    binding.tvDeliveryAddress.text = address
                }
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityShoppingCartBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        setupRecyclerView()
        setupClickListeners()
        updateTotals()
        updateEmptyState()
        updatePaymentMethodDisplay()
    }

    private fun setupToolbar() {
        binding.btnBack.setOnClickListener {
            finish()
        }
    }

    private fun setupRecyclerView() {
        cartAdapter = CartAdapter(CartManager.getItems()) { position ->
            CartManager.removeItem(position)
            cartAdapter.notifyItemRemoved(position)
            cartAdapter.notifyItemRangeChanged(position, CartManager.getItemCount())
            updateTotals()
            updateEmptyState()
        }
        binding.rvCartItems.layoutManager = LinearLayoutManager(this)
        binding.rvCartItems.adapter = cartAdapter
    }

    private fun setupClickListeners() {
        binding.btnPlaceOrder.setOnClickListener {
            if (CartManager.isEmpty()) {
                return@setOnClickListener
            }
            
            val itemCount = CartManager.getItemCount()
            val totalAmount = calculateTotal()
            
            if (selectedPaymentMethod == "Cash on Delivery") {
                // COD: Go directly to Order Confirmation
                CartManager.clearCart()
                val intent = Intent(this, OrderConfirmationActivity::class.java).apply {
                    putExtra("ITEM_COUNT", itemCount)
                    putExtra("TOTAL_AMOUNT", totalAmount)
                    putExtra("PAYMENT_METHOD", "Cash on Delivery")
                }
                startActivity(intent)
                finish()
            } else {
                // Online Payment: Go to Processing screen
                val intent = Intent(this, PaymentProcessingActivity::class.java).apply {
                    putExtra("ITEM_COUNT", itemCount)
                    putExtra("TOTAL_AMOUNT", totalAmount)
                    putExtra("PAYMENT_METHOD", selectedPaymentMethod)
                }
                startActivity(intent)
                finish()
            }
        }

        binding.btnChangeAddress.setOnClickListener {
            val intent = Intent(this, AddAddressActivity::class.java)
            addressLauncher.launch(intent)
        }

        // Payment method row click
        binding.paymentMethodRow.setOnClickListener {
            val intent = Intent(this, PaymentMethodActivity::class.java)
            paymentMethodLauncher.launch(intent)
        }

        // Add more items button
        binding.btnAddMore.setOnClickListener {
            val intent = Intent(this, MedicineShopActivity::class.java)
            startActivity(intent)
        }
    }

    private fun updatePaymentMethodDisplay() {
        binding.tvPaymentMethod.text = selectedPaymentMethod
    }

    private fun updateTotals() {
        val subtotal = CartManager.getTotalAmount()
        val deliveryCharges = if (CartManager.isEmpty()) 0 else 50
        val total = subtotal + deliveryCharges

        binding.tvSubtotal.text = "₹$subtotal"
        binding.tvDeliveryCharges.text = "₹$deliveryCharges"
        binding.tvTotal.text = "₹$total"
        binding.tvBottomTotal.text = "₹$total"
    }

    private fun calculateTotal(): Int {
        return CartManager.getTotalAmount() + if (CartManager.isEmpty()) 0 else 50
    }
    
    private fun updateEmptyState() {
        if (CartManager.isEmpty()) {
            binding.rvCartItems.visibility = View.GONE
            binding.btnPlaceOrder.alpha = 0.5f
        } else {
            binding.rvCartItems.visibility = View.VISIBLE
            binding.btnPlaceOrder.alpha = 1.0f
        }
    }
}
