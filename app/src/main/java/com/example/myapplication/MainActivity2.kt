package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity2 : AppCompatActivity() {

    // 1. Create an ArrayList to hold our cart items
    private val cartItems = ArrayList<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main2)

        val btnAddIceDrink = findViewById<Button>(R.id.btnAddIceDrink)
        val btnAddFood = findViewById<Button>(R.id.btnAddFood)
        val btnAddHotDrink = findViewById<Button>(R.id.btnAddHotDrink)
        val btnAddMatcha = findViewById<Button>(R.id.btnAddMatcha)

        // 2. Add the item to the ArrayList when clicked
        btnAddIceDrink.setOnClickListener {
            cartItems.add("Ice Drink")
            Toast.makeText(this, "Ice Drink added to cart!", Toast.LENGTH_SHORT).show()
        }

        btnAddFood.setOnClickListener {
            cartItems.add("Food Item")
            Toast.makeText(this, "Food added to cart!", Toast.LENGTH_SHORT).show()
        }

        btnAddHotDrink.setOnClickListener {
            cartItems.add("Hot Drink")
            Toast.makeText(this, "Hot Drink added to cart!", Toast.LENGTH_SHORT).show()
        }

        btnAddMatcha.setOnClickListener {
            cartItems.add("Matcha")
            Toast.makeText(this, "Matcha added to cart!", Toast.LENGTH_SHORT).show()
        }

        val viewCartButton = findViewById<Button>(R.id.viewCartButton)
        viewCartButton.setOnClickListener {
            val intent = Intent(this, CartActivity::class.java)
            // 3. Attach the ArrayList to the Intent before starting the activity
            intent.putStringArrayListExtra("CART_ITEMS_LIST", cartItems)
            startActivity(intent)
        }

        val rootView = findViewById<android.view.View>(R.id.main2)
        if (rootView != null) {
            ViewCompat.setOnApplyWindowInsetsListener(rootView) { v, insets ->
                val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
                insets
            }
        }
    }
}