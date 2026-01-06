package com.example.pcodpcostracker

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

data class CartItem(
    val name: String,
    val category: String,
    val price: String,
    val stockStatus: String = ""
)

class CartAdapter(
    private val cartItems: MutableList<CartItem>,
    private val onRemoveClick: (Int) -> Unit
) : RecyclerView.Adapter<CartAdapter.CartViewHolder>() {

    class CartViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val ivMedicineIcon: ImageView = itemView.findViewById(R.id.iv_medicine_icon)
        val tvMedicineName: TextView = itemView.findViewById(R.id.tv_medicine_name)
        val tvCategory: TextView = itemView.findViewById(R.id.tv_category)
        val tvPrice: TextView = itemView.findViewById(R.id.tv_price)
        val tvStockStatus: TextView = itemView.findViewById(R.id.tv_stock_status)
        val btnRemove: TextView = itemView.findViewById(R.id.btn_remove)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_cart, parent, false)
        return CartViewHolder(view)
    }

    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        val item = cartItems[position]

        holder.tvMedicineName.text = item.name
        holder.tvCategory.text = item.category
        holder.tvPrice.text = item.price

        // Show stock status if present
        if (item.stockStatus.isNotEmpty()) {
            holder.tvStockStatus.visibility = View.VISIBLE
            holder.tvStockStatus.text = item.stockStatus
        } else {
            holder.tvStockStatus.visibility = View.GONE
        }

        // Handle remove button click
        holder.btnRemove.setOnClickListener {
            onRemoveClick(holder.adapterPosition)
        }
    }

    override fun getItemCount(): Int = cartItems.size

    fun removeItem(position: Int) {
        if (position >= 0 && position < cartItems.size) {
            cartItems.removeAt(position)
            notifyItemRemoved(position)
            notifyItemRangeChanged(position, cartItems.size)
        }
    }

    fun getItems(): List<CartItem> = cartItems.toList()
}
