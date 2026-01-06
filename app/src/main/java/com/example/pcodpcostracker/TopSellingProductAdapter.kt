package com.example.pcodpcostracker

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.pcodpcostracker.databinding.ItemTopSellingProductBinding

class TopSellingProductAdapter(private val products: List<TopSellingProduct>) :
    RecyclerView.Adapter<TopSellingProductAdapter.TopSellingProductViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int):
            TopSellingProductViewHolder {
        val binding = ItemTopSellingProductBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return TopSellingProductViewHolder(binding)
    }

    override fun onBindViewHolder(holder: TopSellingProductViewHolder, position: Int) {
        holder.bind(products[position])
    }

    override fun getItemCount() = products.size

    inner class TopSellingProductViewHolder(private val binding: ItemTopSellingProductBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(product: TopSellingProduct) {
            binding.productNameText.text = product.name
            binding.soldCountText.text = "${product.soldCount} sold"
            binding.rankText.text = "#${product.rank}"
            binding.revenueText.text = product.revenue
        }
    }
}