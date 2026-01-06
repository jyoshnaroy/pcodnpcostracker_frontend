package com.example.pcodpcostracker

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.view.animation.AnimationUtils
import com.example.pcodpcostracker.databinding.ActivityMedicineShopBinding

class MedicineShopActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMedicineShopBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMedicineShopBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        setupRecyclerViews()
        setupClickListeners()
        setupBottomNavigation()
        applyAnimations()
    }

    private fun setupToolbar() {
        binding.btnBack.setOnClickListener {
            finish()
        }
    }

    private fun setupRecyclerViews() {
        // Populate categories with click listener to open SearchMedicinesActivity
        val categories = listOf(
            Triple("PCOS Medicines", R.drawable.ic_pcos_medicines, R.color.pink_100),
            Triple("Supplements", R.drawable.ic_supplements, R.color.green_100),
            Triple("Vitamins", R.drawable.ic_vitamins, R.color.purple_100),
            Triple("Hormonal", R.drawable.ic_hormonal, R.color.blue_100)
        )
        binding.categoryRecyclerView.adapter = CategoryAdapter(categories) { categoryName ->
            // Navigate to SearchMedicinesActivity with category filter
            val intent = Intent(this, SearchMedicinesActivity::class.java)
            intent.putExtra("CATEGORY", categoryName)
            startActivity(intent)
        }

        // Populate popular products
        val popularProducts = listOf(
            Quartet("Inositol Powder", "Supplement", "₹850", "4.8"),
            Quartet("Vitamin D3 60K", "Vitamin", "₹85", "4.6"),
            Quartet("Omega-3 Capsules", "Supplement", "₹450", "4.7")
        )
        binding.popularProductsRecyclerView.adapter = ProductAdapter(popularProducts)
    }

    private fun setupClickListeners() {
        binding.shopManagementButton.setOnClickListener {
            startActivity(Intent(this, AdminDashboardActivity::class.java))
        }

        // Navigate to SearchMedicinesActivity when search bar is clicked/focused
        binding.searchEditText.setOnFocusChangeListener { _, hasFocus ->
            if (hasFocus) {
                binding.searchEditText.clearFocus()
                startActivity(Intent(this, SearchMedicinesActivity::class.java))
            }
        }
        binding.searchEditText.setOnClickListener {
            startActivity(Intent(this, SearchMedicinesActivity::class.java))
        }

        // Navigate to ShoppingCartActivity when cart FAB is clicked
        binding.fabCart.setOnClickListener {
            startActivity(Intent(this, ShoppingCartActivity::class.java))
        }
    }

    private fun setupBottomNavigation() {
        binding.bottomNavigationView.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.navigation_home -> {
                    startActivity(Intent(this, DashboardActivity::class.java))
                    finish()
                    true
                }
                R.id.navigation_ai_chat -> {
                    startActivity(Intent(this, AiChatActivity::class.java))
                    finish()
                    true
                }
                R.id.navigation_reports -> {
                    startActivity(Intent(this, MedicalReportsActivity::class.java))
                    finish()
                    true
                }
                R.id.navigation_profile -> {
                    startActivity(Intent(this, ProfileSettingsActivity::class.java))
                    finish()
                    true
                }
                else -> false
            }
        }
    }

    private fun applyAnimations() {
        // --- CORRECTED ANIMATION LOGIC ---
        // Animate the static views, but not the RecyclerViews themselves.
        val viewsToAnimate: List<View> = listOf(
            binding.searchEditText,
            binding.shopByCategoryTitle,
            binding.popularForPcosTitle,
            binding.shopManagementButton,
            binding.fabCart
        )

        viewsToAnimate.forEachIndexed { index, view ->
            val animation = AnimationUtils.loadAnimation(this, R.anim.fade_in_slide_up).apply {
                startOffset = (index * 80).toLong()
            }
            view.startAnimation(animation)
        }
    }
}

// Helper class for products
data class Quartet<A, B, C, D>(val first: A, val second: B, val third: C, val fourth: D)

