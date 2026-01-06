package com.example.pcodpcostracker

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.widget.ArrayAdapter
import android.widget.EditText
import android.widget.ImageView
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.google.android.material.button.MaterialButton

class MealPlanTrackerActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_meal_plan_tracker)

        // Back button
        findViewById<ImageView>(R.id.btn_back).setOnClickListener {
            finish()
        }

        // Favorite button
        findViewById<ImageView>(R.id.btn_favorite).setOnClickListener {
            Toast.makeText(this, "Added to favorites", Toast.LENGTH_SHORT).show()
        }

        // Quick Add Food button
        findViewById<MaterialButton>(R.id.btn_quick_add).setOnClickListener {
            showQuickAddFoodBottomSheet()
        }

        // Add Dinner button
        findViewById<android.widget.TextView>(R.id.btn_add_dinner).setOnClickListener {
            showQuickAddFoodBottomSheet()
        }
    }

    private fun showQuickAddFoodBottomSheet() {
        val bottomSheetDialog = BottomSheetDialog(this)
        val bottomSheetView = LayoutInflater.from(this).inflate(
            R.layout.bottom_sheet_quick_add_food,
            null
        )

        // Setup Meal Type Spinner
        val mealTypes = arrayOf("Breakfast", "Lunch", "Snacks", "Dinner")
        val spinner = bottomSheetView.findViewById<Spinner>(R.id.spinner_meal_type)
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, mealTypes)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner.adapter = adapter

        // Close button
        bottomSheetView.findViewById<ImageView>(R.id.btn_close).setOnClickListener {
            bottomSheetDialog.dismiss()
        }

        // Cancel button
        bottomSheetView.findViewById<MaterialButton>(R.id.btn_cancel).setOnClickListener {
            bottomSheetDialog.dismiss()
        }

        // OK button
        bottomSheetView.findViewById<MaterialButton>(R.id.btn_ok).setOnClickListener {
            val foodName = bottomSheetView.findViewById<EditText>(R.id.et_food_name).text.toString()
            val calories = bottomSheetView.findViewById<EditText>(R.id.et_calories).text.toString()
            val protein = bottomSheetView.findViewById<EditText>(R.id.et_protein).text.toString()
            val carbs = bottomSheetView.findViewById<EditText>(R.id.et_carbs).text.toString()
            val fats = bottomSheetView.findViewById<EditText>(R.id.et_fats).text.toString()
            val mealType = spinner.selectedItem.toString()

            if (foodName.isNotEmpty() && calories.isNotEmpty()) {
                Toast.makeText(
                    this,
                    "Added: $foodName ($calories cal) to $mealType",
                    Toast.LENGTH_SHORT
                ).show()
                bottomSheetDialog.dismiss()
            } else {
                Toast.makeText(this, "Please enter food name and calories", Toast.LENGTH_SHORT).show()
            }
        }

        bottomSheetDialog.setContentView(bottomSheetView)
        bottomSheetDialog.show()
    }
}
