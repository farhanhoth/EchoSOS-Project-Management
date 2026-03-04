package com.example.myapplication

import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class CartActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_cart)

        val cartContainer = findViewById<LinearLayout>(R.id.cartItemsContainer)
        val emptyCartText = findViewById<TextView>(R.id.emptyCartText)
        val checkoutButton = findViewById<Button>(R.id.checkoutButton)

        // 1. Retrieve the ArrayList passed from MainActivity2
        val cartItems = intent.getStringArrayListExtra("CART_ITEMS_LIST")

        // 2. Check if the list is valid and has items
        if (cartItems != null && cartItems.isNotEmpty()) {

            // Hide the "empty cart" message
            emptyCartText.visibility = View.GONE

            // Loop through the list and create a new TextView for each item
            for (item in cartItems) {
                val textView = TextView(this)
                textView.text = "• $item"
                textView.textSize = 18f
                textView.setTextColor(Color.parseColor("#333333"))
                textView.setPadding(0, 8, 0, 8)

                // Add the text to the visual container
                cartContainer.addView(textView)
            }
        }

        checkoutButton.setOnClickListener {
            if (cartItems.isNullOrEmpty()) {
                Toast.makeText(this, "Your cart is empty!", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Proceeding to checkout with ${cartItems.size} items...", Toast.LENGTH_SHORT).show()
            }
        }

        val rootView = findViewById<View>(R.id.mainCart)
        if (rootView != null) {
            ViewCompat.setOnApplyWindowInsetsListener(rootView) { v, insets ->
                val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
                insets
            }
        }
    }
}