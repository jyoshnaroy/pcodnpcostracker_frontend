package com.example.pcodpcostracker

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.AnimationUtils
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ProductAdapter(private val products: List<Quartet<String, String, String, String>>) :
    RecyclerView.Adapter<ProductAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val productImage: ImageView = view.findViewById(R.id.product_image)
        val productName: TextView = view.findViewById(R.id.product_name)
        val productSupplement: TextView = view.findViewById(R.id.product_supplement)
        val productPrice: TextView = view.findViewById(R.id.product_price)
        val productRating: TextView = view.findViewById(R.id.product_rating)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_product_card, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val (name, supplement, price, rating) = products[position]
        holder.productName.text = name
        holder.productSupplement.text = supplement
        holder.productPrice.text = price
        holder.productRating.text = rating
        holder.productImage.setImageResource(R.drawable.ic_product_pill)

        // --- ADDING THE ANIMATION HERE ---
        val animation = AnimationUtils.loadAnimation(holder.itemView.context, R.anim.fade_in_slide_up)
        holder.itemView.startAnimation(animation)

        // --- ADDING CLICK LISTENER FOR PRODUCT DETAILS ---
        holder.itemView.setOnClickListener {
            val context = holder.itemView.context
            val intent = Intent(context, MedicineDetailsActivity::class.java).apply {
                putExtra("MEDICINE_NAME", name)
                putExtra("CATEGORY", supplement)
                putExtra("PRICE", price)
                putExtra("RATING", rating)
            }
            context.startActivity(intent)
        }
    }

    override fun getItemCount() = products.size
}