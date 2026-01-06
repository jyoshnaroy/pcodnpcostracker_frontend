package com.example.pcodpcostracker

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.AnimationUtils
import android.widget.ImageView
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.card.MaterialCardView

class CategoryAdapter(
    private val categories: List<Triple<String, Int, Int>>,
    private val onCategoryClick: ((String) -> Unit)? = null
) : RecyclerView.Adapter<CategoryAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val categoryIcon: ImageView = view.findViewById(R.id.category_icon)
        val categoryName: TextView = view.findViewById(R.id.category_name)
        val card: MaterialCardView = view as MaterialCardView
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_category_card, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val (name, iconRes, colorRes) = categories[position]
        holder.categoryName.text = name
        holder.categoryIcon.setImageResource(iconRes)
        holder.card.setCardBackgroundColor(ContextCompat.getColor(holder.itemView.context, colorRes))

        // --- ADDING THE ANIMATION HERE ---
        val animation = AnimationUtils.loadAnimation(holder.itemView.context, R.anim.fade_in_slide_up)
        holder.itemView.startAnimation(animation)

        // Handle category click
        holder.card.setOnClickListener {
            onCategoryClick?.invoke(name)
        }
    }

    override fun getItemCount() = categories.size
}