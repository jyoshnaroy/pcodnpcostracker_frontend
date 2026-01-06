package com.example.pcodpcostracker

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import com.google.android.material.appbar.MaterialToolbar

class OrderDetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_order_details)

        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        toolbar.setNavigationOnClickListener {
            finish()
        }

        val backToOrdersButton = findViewById<Button>(R.id.back_to_orders_button)
        backToOrdersButton.setOnClickListener {
            finish()
        }

        val acceptOrderButton = findViewById<Button>(R.id.accept_order_button)
        acceptOrderButton.setOnClickListener {
            finish()
        }
    }
}