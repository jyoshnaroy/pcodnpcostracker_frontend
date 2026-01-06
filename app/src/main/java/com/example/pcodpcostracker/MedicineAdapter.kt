package com.example.pcodpcostracker

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

data class Medicine(
    val name: String,
    val category: String,
    val price: String,
    val rating: String,
    val stockStatus: String = ""
)

class MedicineAdapter(private val medicines: List<Medicine>) :
    RecyclerView.Adapter<MedicineAdapter.MedicineViewHolder>() {

    class MedicineViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val ivMedicineIcon: ImageView = itemView.findViewById(R.id.iv_medicine_icon)
        val tvMedicineName: TextView = itemView.findViewById(R.id.tv_medicine_name)
        val tvCategory: TextView = itemView.findViewById(R.id.tv_category)
        val tvPrice: TextView = itemView.findViewById(R.id.tv_price)
        val tvRating: TextView = itemView.findViewById(R.id.tv_rating)
        val tvStockStatus: TextView = itemView.findViewById(R.id.tv_stock_status)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MedicineViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_medicine, parent, false)
        return MedicineViewHolder(view)
    }

    override fun onBindViewHolder(holder: MedicineViewHolder, position: Int) {
        val medicine = medicines[position]
        
        holder.tvMedicineName.text = medicine.name
        holder.tvCategory.text = medicine.category
        holder.tvPrice.text = medicine.price
        holder.tvRating.text = medicine.rating
        
        // Show stock status if present
        if (medicine.stockStatus.isNotEmpty()) {
            holder.tvStockStatus.visibility = View.VISIBLE
            holder.tvStockStatus.text = medicine.stockStatus
        } else {
            holder.tvStockStatus.visibility = View.GONE
        }

        // Navigate to MedicineDetailsActivity when clicked
        holder.itemView.setOnClickListener {
            val context = holder.itemView.context
            val intent = Intent(context, MedicineDetailsActivity::class.java).apply {
                putExtra("MEDICINE_NAME", medicine.name)
                putExtra("CATEGORY", medicine.category)
                putExtra("PRICE", medicine.price)
                putExtra("RATING", medicine.rating)
            }
            context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int = medicines.size
}
