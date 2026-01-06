package com.example.pcodpcostracker

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.pcodpcostracker.databinding.ActivitySalesReportBinding

data class TopSellingProduct(val name: String, val soldCount: Int, val rank: Int, val revenue: String)

class SalesReportActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySalesReportBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySalesReportBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.toolbar.setNavigationOnClickListener {
            finish()
        }

        val topSellingProducts = listOf(
            TopSellingProduct("Myo-Inositol Supplement", 4856, 1, "₹7,28,400"),
            TopSellingProduct("Metformin 500mg", 3982, 2, "₹5,57,480"),
            TopSellingProduct("Vitamin D3 Capsules", 3245, 3, "₹4,86,750"),
            TopSellingProduct("Omega-3 Fish Oil", 2812, 4, "₹4,21,800"),
            TopSellingProduct("Folic Acid Tablets", 2456, 5, "₹3,68,400"),
            TopSellingProduct("Spearmint Tea", 2134, 6, "₹3,20,100")
        )

        binding.topSellingProductsRecyclerView.layoutManager = LinearLayoutManager(this)
        binding.topSellingProductsRecyclerView.adapter = TopSellingProductAdapter(topSellingProducts)
        binding.topSellingProductsRecyclerView.isNestedScrollingEnabled = false
    }
}