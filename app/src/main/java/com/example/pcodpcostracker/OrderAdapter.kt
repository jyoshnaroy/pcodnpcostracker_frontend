package com.example.pcodpcostracker

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.pcodpcostracker.databinding.ItemOrderBinding

class OrderAdapter(private val orders: List<Order>) :
    RecyclerView.Adapter<OrderAdapter.OrderViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int):
            OrderViewHolder {
        val binding = ItemOrderBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return OrderViewHolder(binding)
    }

    override fun onBindViewHolder(holder: OrderViewHolder, position: Int) {
        holder.bind(orders[position])
    }

    override fun getItemCount() = orders.size

    inner class OrderViewHolder(private val binding: ItemOrderBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(order: Order) {
            binding.orderIdText.text = order.id
            binding.customerNameText.text = order.customerName
            binding.timeAgoText.text = order.timeAgo
            binding.itemCountText.text = "${order.itemCount} items"
            binding.priceText.text = order.price

            binding.viewDetailsButton.setOnClickListener {
                val context = it.context
                val intent = Intent(context, OrderDetailActivity::class.java)
                context.startActivity(intent)
            }
        }
    }
}