package com.campusbites.app.activities

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.campusbites.app.R

class FoodDetailsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_food_details)

        val txtFoodName = findViewById<TextView>(R.id.txtFoodName)
        val btnWriteReview = findViewById<Button>(R.id.btnWriteReview)
        val btnViewReviews = findViewById<Button>(R.id.btnViewReviews)

        // Get selected food
        val foodName = intent.getStringExtra("foodName") ?: "Paneer Roll"

        // Show selected food
        txtFoodName.text = foodName

        // Open Write Review page
        btnWriteReview.setOnClickListener {

            val reviewIntent = Intent(this, WriteReviewActivity::class.java)
            reviewIntent.putExtra("foodName", foodName)
            startActivity(reviewIntent)

        }

        // Open Review page
        btnViewReviews.setOnClickListener {

            val reviewIntent = Intent(this, ReviewActivity::class.java)
            reviewIntent.putExtra("foodName", foodName)
            startActivity(reviewIntent)

        }
    }
}