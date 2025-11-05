package com.example.davaleba2

import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class OrderActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_order)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.order_header_bar)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, 0, systemBars.right, 0)
            insets.consumeSystemWindowInsets()
        }

        // 1. Get data passed from DetailActivity
        val selectedSize = intent.getStringExtra("EXTRA_COFFEE_SIZE") ?: "N/A"

        // 2. Display the selected size in the Order Summary
        val coffeeDetailsText: TextView = findViewById(R.id.text_coffee_details)
        coffeeDetailsText.text = "Deep Foam, Size: $selectedSize"

        // 3. Set up Back Button Navigation
        val backButton: ImageButton = findViewById(R.id.btn_order_back)
        backButton.setOnClickListener {
            // Finish this activity to go back to the previous one (DetailActivity)
            finish()
        }

        // 4. Set up Final Order Button
        val finalOrderButton: Button = findViewById(R.id.btn_final_order)
        finalOrderButton.setOnClickListener {
            Toast.makeText(this, "Order Placed! Size: $selectedSize", Toast.LENGTH_LONG).show()
            // Here you would typically navigate to a confirmation screen or main screen
            // For now, we just display the toast and finish.
            finish()
        }
    }
}