package com.example.pcodpcostracker

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.pcodpcostracker.databinding.ActivityMedicineDetailsBinding

class MedicineDetailsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMedicineDetailsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMedicineDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        loadMedicineDetails()
        setupClickListeners()
    }

    private fun setupToolbar() {
        binding.btnBack.setOnClickListener {
            finish()
        }
    }

    private fun loadMedicineDetails() {
        // Get medicine details from intent
        val medicineName = intent.getStringExtra("MEDICINE_NAME") ?: "Medicine"
        val category = intent.getStringExtra("CATEGORY") ?: "Supplement"
        val price = intent.getStringExtra("PRICE") ?: "₹0"
        val rating = intent.getStringExtra("RATING") ?: "4.5"

        // Set basic info
        binding.tvMedicineName.text = medicineName
        binding.tvCategory.text = category
        binding.tvPrice.text = price
        binding.tvRating.text = rating

        // Set dynamic description based on medicine
        val description = getMedicineDescription(medicineName, category)
        binding.tvDescription.text = description

        // Set dynamic dosage & usage based on medicine
        setDosageInstructions(medicineName, category)

        // Set dynamic side effects based on medicine
        val sideEffects = getSideEffects(medicineName, category)
        binding.tvSideEffects.text = sideEffects
    }

    private fun getMedicineDescription(name: String, category: String): String {
        return when {
            name.contains("Metformin", ignoreCase = true) -> 
                "Metformin ${name.substringAfter("Metformin").trim()} is commonly prescribed for managing PCOS symptoms. It helps regulate menstrual cycles, improve insulin sensitivity, and reduce androgen levels. Always take as directed by your healthcare provider."
            
            name.contains("Inositol", ignoreCase = true) ->
                "$name is a natural supplement that supports hormonal balance and ovarian function in women with PCOS. It may help improve insulin sensitivity and regulate menstrual cycles. Best taken daily for optimal results."
            
            name.contains("Vitamin D", ignoreCase = true) ->
                "$name is essential for bone health, immune function, and may help improve insulin resistance in PCOS. Many women with PCOS have vitamin D deficiency, making supplementation important."
            
            name.contains("Omega", ignoreCase = true) ->
                "$name provides essential fatty acids that support heart health and may help reduce inflammation associated with PCOS. Regular intake can help manage cholesterol and triglyceride levels."
            
            name.contains("Folic Acid", ignoreCase = true) ->
                "$name is a B vitamin essential for cell growth and development. It's particularly important for women planning pregnancy and helps in DNA synthesis and red blood cell formation."
            
            name.contains("Evening Primrose", ignoreCase = true) ->
                "$name is a natural supplement rich in gamma-linolenic acid (GLA). It may help with hormonal balance, reduce PMS symptoms, and support skin health in women with PCOS."
            
            name.contains("Spearmint", ignoreCase = true) ->
                "$name has anti-androgenic properties that may help reduce excess facial hair growth (hirsutism) in women with PCOS. Drink regularly for best results."
            
            name.contains("Berberine", ignoreCase = true) ->
                "$name is a natural compound that may help improve insulin sensitivity and metabolic health in PCOS. It works similarly to metformin but is derived from plants."
            
            name.contains("NAC", ignoreCase = true) || name.contains("N-Acetyl", ignoreCase = true) ->
                "$name is an antioxidant that may help improve insulin sensitivity, reduce inflammation, and support ovulation in women with PCOS."
            
            name.contains("DIM", ignoreCase = true) ->
                "$name (Diindolylmethane) supports healthy estrogen metabolism and hormonal balance. It's derived from cruciferous vegetables and may help manage PCOS symptoms."
            
            name.contains("Zinc", ignoreCase = true) ->
                "$name is an essential mineral that supports immune function, wound healing, and hormone production. It may help reduce acne and hair loss associated with PCOS."
            
            name.contains("Chromium", ignoreCase = true) ->
                "$name helps improve insulin sensitivity and glucose metabolism. It may be beneficial for managing blood sugar levels in women with PCOS."
            
            name.contains("B12", ignoreCase = true) ->
                "$name is essential for nerve function, red blood cell formation, and energy production. Women taking metformin may need B12 supplementation."
            
            else ->
                "$name is a ${category.lowercase()} that supports overall health and wellness. Consult your healthcare provider for personalized dosage recommendations."
        }
    }

    private fun setDosageInstructions(name: String, category: String) {
        val dosageList = when {
            name.contains("Metformin", ignoreCase = true) -> listOf(
                "Take as prescribed by your doctor",
                "Usually taken with or after meals",
                "Do not exceed recommended dosage",
                "Store in a cool, dry place"
            )
            name.contains("Inositol", ignoreCase = true) -> listOf(
                "Take 2-4 grams daily as directed",
                "Can be mixed with water or juice",
                "Best taken in divided doses",
                "Store in a cool, dry place"
            )
            name.contains("Vitamin D", ignoreCase = true) -> listOf(
                "Take once weekly or as prescribed",
                "Best taken with a fatty meal",
                "Get blood levels checked regularly",
                "Store away from direct sunlight"
            )
            name.contains("Omega", ignoreCase = true) -> listOf(
                "Take 1-2 capsules daily with meals",
                "Store in refrigerator after opening",
                "Do not exceed recommended dose",
                "Consult doctor if on blood thinners"
            )
            category.contains("Supplement", ignoreCase = true) -> listOf(
                "Take as directed on the label",
                "Usually taken with meals",
                "Maintain consistent daily intake",
                "Store in a cool, dry place"
            )
            category.contains("Vitamin", ignoreCase = true) -> listOf(
                "Take as directed on the label",
                "Best absorbed with food",
                "Do not exceed daily recommended dose",
                "Store away from moisture and heat"
            )
            category.contains("Hormonal", ignoreCase = true) -> listOf(
                "Follow package instructions carefully",
                "Consistency is key for results",
                "Monitor your body's response",
                "Consult doctor before starting"
            )
            else -> listOf(
                "Take as prescribed by your doctor",
                "Usually taken with or after meals",
                "Do not exceed recommended dosage",
                "Store in a cool, dry place"
            )
        }

        binding.tvDosage1.text = dosageList.getOrElse(0) { "" }
        binding.tvDosage2.text = dosageList.getOrElse(1) { "" }
        binding.tvDosage3.text = dosageList.getOrElse(2) { "" }
        binding.tvDosage4.text = dosageList.getOrElse(3) { "" }
    }

    private fun getSideEffects(name: String, category: String): String {
        return when {
            name.contains("Metformin", ignoreCase = true) ->
                "Common side effects may include nausea, diarrhea, or stomach upset. Consult your doctor if symptoms persist or worsen."
            
            name.contains("Inositol", ignoreCase = true) ->
                "Generally well-tolerated. Some may experience mild digestive discomfort. Reduce dose if stomach upset occurs."
            
            name.contains("Vitamin D", ignoreCase = true) ->
                "Usually well-tolerated at recommended doses. Excessive intake may cause nausea, weakness, or kidney problems."
            
            name.contains("Omega", ignoreCase = true) ->
                "May cause fishy aftertaste or burps. Rarely, may cause digestive upset. Take with meals to minimize effects."
            
            category.contains("Supplement", ignoreCase = true) ->
                "Side effects are generally rare. Discontinue and consult a doctor if you experience any allergic reactions."
            
            category.contains("Vitamin", ignoreCase = true) ->
                "Vitamins are generally safe. Excessive doses may cause adverse effects. Stick to recommended dosage."
            
            category.contains("Hormonal", ignoreCase = true) ->
                "May affect hormone levels. Monitor for any changes and consult your healthcare provider regularly."
            
            else ->
                "Common side effects may include nausea, diarrhea, or stomach upset. Consult your doctor if symptoms persist or worsen."
        }
    }

    private fun setupClickListeners() {
        binding.btnAddToCart.setOnClickListener {
            val medicineName = intent.getStringExtra("MEDICINE_NAME") ?: "Medicine"
            val category = intent.getStringExtra("CATEGORY") ?: "Supplement"
            val price = intent.getStringExtra("PRICE") ?: "₹0"
            
            // Add item to CartManager
            CartManager.addItem(medicineName, category, price)
            
            Toast.makeText(this, "$medicineName added to cart!", Toast.LENGTH_SHORT).show()
        }
    }
}
