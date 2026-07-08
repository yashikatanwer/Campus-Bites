package com.campusbites.app.activities

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.campusbites.app.R
import com.campusbites.app.models.Review
import com.google.firebase.database.FirebaseDatabase

class WriteReviewActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_write_review)

        val foodName = intent.getStringExtra("foodName") ?: "Paneer Roll"

        findViewById<TextView>(R.id.txtFoodName).text = foodName

        val ratingBar = findViewById<RatingBar>(R.id.ratingBar)
        val etReview = findViewById<EditText>(R.id.etReview)

        val cbFresh = findViewById<CheckBox>(R.id.cbFresh)
        val cbHygienic = findViewById<CheckBox>(R.id.cbHygienic)
        val cbWorthPrice = findViewById<CheckBox>(R.id.cbWorthPrice)

        val cbTooOily = findViewById<CheckBox>(R.id.cbTooOily)
        val cbTooSpicy = findViewById<CheckBox>(R.id.cbTooSpicy)
        val cbColdFood = findViewById<CheckBox>(R.id.cbColdFood)
        val cbStaleFood = findViewById<CheckBox>(R.id.cbStaleFood)
        val cbHygieneIssue = findViewById<CheckBox>(R.id.cbHygieneIssue)

        val btn = findViewById<Button>(R.id.btnSubmitReview)

        val database = FirebaseDatabase.getInstance(
            "https://campusbites-8e948-default-rtdb.asia-southeast1.firebasedatabase.app"
        ).reference

        btn.setOnClickListener {

            val review = Review(

                foodName = foodName,
                rating = ratingBar.rating,
                review = etReview.text.toString(),

                fresh = cbFresh.isChecked,
                hygienic = cbHygienic.isChecked,
                worthPrice = cbWorthPrice.isChecked,

                tooOily = cbTooOily.isChecked,
                tooSpicy = cbTooSpicy.isChecked,
                coldFood = cbColdFood.isChecked,
                staleFood = cbStaleFood.isChecked,
                hygieneIssue = cbHygieneIssue.isChecked
            )

            database.child("Reviews")
                .child(foodName)
                .push()
                .setValue(review)
                .addOnSuccessListener {

                    Toast.makeText(
                        this,
                        "Review Submitted",
                        Toast.LENGTH_SHORT
                    ).show()

                    finish()
                }
                .addOnFailureListener {

                    Toast.makeText(
                        this,
                        it.message,
                        Toast.LENGTH_LONG
                    ).show()
                }
        }
    }
}