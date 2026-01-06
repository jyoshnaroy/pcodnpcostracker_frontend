package com.example.pcodpcostracker

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.pcodpcostracker.databinding.ActivityProcessOrdersBinding

data class Order(val id: String, val customerName: String, val timeAgo: String, val itemCount: Int, val price: String)

class ProcessOrdersActivity : AppCompatActivity() {

    private lateinit var binding: ActivityProcessOrdersBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProcessOrdersBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.toolbar.setNavigationOnClickListener {
            finish()
        }

        val orders = listOf(
            Order("#ORD-2451", "Sarah Johnson", "10 mins ago", 3, "₹1,245"),
            Order("#ORD-2450", "Priya Kumar", "25 mins ago", 2, "₹890"),
            Order("#ORD-2449", "Anjali Mehta", "1 hour ago", 5, "₹2,150")
        )

        binding.ordersRecyclerView.layoutManager = LinearLayoutManager(this)
        binding.ordersRecyclerView.adapter = OrderAdapter(orders)
    }
}