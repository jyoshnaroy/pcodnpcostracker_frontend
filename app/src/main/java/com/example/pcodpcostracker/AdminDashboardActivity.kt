package com.example.pcodpcostracker

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.example.pcodpcostracker.databinding.ActivityAdminDashboardBinding

class AdminDashboardActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAdminDashboardBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAdminDashboardBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.toolbar.setNavigationOnClickListener {
            finish()
        }

        binding.viewShopCard.setOnClickListener {
            startActivity(Intent(this, MedicineShopActivity::class.java))
        }

        binding.addProductCard.setOnClickListener {
            startActivity(Intent(this, AddProductActivity::class.java))
        }

        binding.processOrdersCard.setOnClickListener {
            startActivity(Intent(this, ProcessOrdersActivity::class.java))
        }

        binding.salesReportCard.setOnClickListener {
            startActivity(Intent(this, SalesReportActivity::class.java))
        }
    }
}