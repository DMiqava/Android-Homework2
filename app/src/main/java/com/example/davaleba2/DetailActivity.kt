package com.example.davaleba2

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class DetailActivity : AppCompatActivity() {

    private lateinit var btnS: Button
    private lateinit var btnM: Button
    private lateinit var btnL: Button
    private lateinit var btnBuyNow: Button

    // Keep track of the currently selected size
    private var selectedSize: String = "M"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_detail)

        // Find buttons
        btnS = findViewById(R.id.btn_size_s)
        btnM = findViewById(R.id.btn_size_m)
        btnL = findViewById(R.id.btn_size_l)
        btnBuyNow = findViewById(R.id.btn_buy_now)

        // Set initial selected state to M
        setSelectedButton(btnM)

        // Set listeners for size selection
        btnS.setOnClickListener { setSelectedButton(btnS) }
        btnM.setOnClickListener { setSelectedButton(btnM) }
        btnL.setOnClickListener { setSelectedButton(btnL) }

        // Set up the back button
        val btnBack: ImageButton = findViewById(R.id.btn_back)
        btnBack.setOnClickListener {
            finish() // Closes this activity and returns to MainActivity
        }

        // Set up the Buy Now button to navigate to OrderActivity
        btnBuyNow.setOnClickListener {
            val intent = Intent(this, OrderActivity::class.java).apply {
                // Pass the selected size to the next activity
                putExtra("EXTRA_COFFEE_SIZE", selectedSize)
            }
            startActivity(intent)
        }

        // Apply window insets for edge-to-edge
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.header_bar)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, 0)
            insets
        }
    }

    // Function to handle selection logic and visual state
    private fun setSelectedButton(selectedButton: Button) {
        // Reset all buttons to default state
        resetButtonState(btnS)
        resetButtonState(btnM)
        resetButtonState(btnL)

        // Apply selected state to the clicked button
        selectedButton.setBackgroundResource(R.drawable.size_button_selected)
        selectedButton.setTextColor(ContextCompat.getColor(this, R.color.coffee_brown))

        // Update the selected size state
        selectedSize = selectedButton.text.toString()
    }

    // Function to set button to the unselected/default state
    private fun resetButtonState(button: Button) {
        button.setBackgroundResource(R.drawable.size_button_default)
        button.setTextColor(ContextCompat.getColor(this, R.color.black))
    }
}