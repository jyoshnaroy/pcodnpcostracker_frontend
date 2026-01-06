package com.example.pcodpcostracker

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.pcodpcostracker.databinding.ActivitySearchMedicinesBinding

class SearchMedicinesActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySearchMedicinesBinding
    private lateinit var adapter: MedicineAdapter
    private var allMedicines: List<Medicine> = emptyList()
    private var categoryFilter: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySearchMedicinesBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Get category filter from intent if passed
        categoryFilter = intent.getStringExtra("CATEGORY")

        setupToolbar()
        setupMedicinesList()
        setupSearch()
    }

    private fun setupToolbar() {
        binding.btnBack.setOnClickListener {
            finish()
        }
    }

    private fun setupMedicinesList() {
        // Sample medicines data
        allMedicines = listOf(
            Medicine("Metformin 500mg", "PCOS Medicine", "₹12", "4.5", stockStatus = "0"),
            Medicine("Metformin 850mg", "PCOS Medicine", "₹18", "4.6", stockStatus = "0"),
            Medicine("Inositol Powder 30g", "Supplement", "₹850", "4.8"),
            Medicine("Myo-Inositol Capsules", "Supplement", "₹950", "4.7"),
            Medicine("Vitamin D3 60K", "Vitamin", "₹85", "4.6"),
            Medicine("Folic Acid 5mg", "Vitamin", "₹45", "4.4"),
            Medicine("Omega-3 Capsules", "Supplement", "₹450", "4.7"),
            Medicine("Evening Primrose Oil", "Hormonal", "₹380", "4.3"),
            Medicine("Spearmint Tea", "Hormonal", "₹250", "4.5"),
            Medicine("Vitamin B12", "Vitamin", "₹120", "4.6"),
            Medicine("Zinc Tablets", "Supplement", "₹180", "4.4"),
            Medicine("Chromium Picolinate", "Supplement", "₹320", "4.2"),
            Medicine("Berberine", "PCOS Medicine", "₹650", "4.5"),
            Medicine("N-Acetyl Cysteine", "Supplement", "₹480", "4.6"),
            Medicine("DIM Supplement", "Hormonal", "₹550", "4.4")
        )

        // Apply category filter if present
        val filteredMedicines = if (categoryFilter != null) {
            allMedicines.filter { it.category.equals(categoryFilter, ignoreCase = true) ||
                    categoryFilter!!.contains(it.category, ignoreCase = true) ||
                    it.category.contains(categoryFilter!!, ignoreCase = true)
            }
        } else {
            allMedicines
        }

        updateList(filteredMedicines)
    }

    private fun updateList(medicines: List<Medicine>) {
        adapter = MedicineAdapter(medicines)
        binding.rvMedicines.layoutManager = LinearLayoutManager(this)
        binding.rvMedicines.adapter = adapter
        binding.tvResultsCount.text = "${medicines.size} medicines found"
    }

    private fun setupSearch() {
        // If category is passed, pre-fill search
        categoryFilter?.let {
            binding.etSearch.setText(it)
        }

        binding.etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                filterMedicines(s.toString())
            }
        })

        binding.btnFilter.setOnClickListener {
            showFilterDialog()
        }
    }

    private fun showFilterDialog() {
        val options = arrayOf(
            "All Categories",
            "PCOS Medicine",
            "Supplement",
            "Vitamin",
            "Hormonal",
            "---",
            "Price: Low to High",
            "Price: High to Low",
            "Name: A to Z"
        )

        androidx.appcompat.app.AlertDialog.Builder(this)
            .setTitle("Filter & Sort")
            .setItems(options) { _, which ->
                when (which) {
                    0 -> updateList(allMedicines) // All Categories
                    1 -> filterByCategory("PCOS Medicine")
                    2 -> filterByCategory("Supplement")
                    3 -> filterByCategory("Vitamin")
                    4 -> filterByCategory("Hormonal")
                    6 -> sortByPrice(ascending = true)
                    7 -> sortByPrice(ascending = false)
                    8 -> sortByName()
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun filterByCategory(category: String) {
        val filtered = allMedicines.filter { it.category.equals(category, ignoreCase = true) }
        updateList(filtered)
    }

    private fun sortByPrice(ascending: Boolean) {
        val sorted = allMedicines.sortedBy { 
            it.price.replace("₹", "").replace(",", "").toIntOrNull() ?: 0 
        }
        updateList(if (ascending) sorted else sorted.reversed())
    }

    private fun sortByName() {
        val sorted = allMedicines.sortedBy { it.name }
        updateList(sorted)
    }

    private fun filterMedicines(query: String) {
        val filtered = if (query.isEmpty()) {
            allMedicines
        } else {
            allMedicines.filter {
                it.name.contains(query, ignoreCase = true) ||
                        it.category.contains(query, ignoreCase = true)
            }
        }
        updateList(filtered)
    }
}
