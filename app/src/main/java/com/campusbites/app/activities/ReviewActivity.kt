package com.campusbites.app.activities

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.campusbites.app.R
import com.campusbites.app.models.Review
import com.google.firebase.database.*

class ReviewActivity : AppCompatActivity() {

    private lateinit var txtFoodName: TextView
    private lateinit var txtAverageRating: TextView
    private lateinit var txtQuality: TextView
    private lateinit var txtFresh: TextView
    private lateinit var txtHygienic: TextView
    private lateinit var txtWorthPrice: TextView
    private lateinit var txtTooOily: TextView
    private lateinit var txtTooSpicy: TextView
    private lateinit var txtColdFood: TextView
    private lateinit var txtHygieneIssue: TextView
    private lateinit var txtReviews: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_review)

        txtFoodName = findViewById(R.id.txtFoodName)
        txtAverageRating = findViewById(R.id.txtAverageRating)
        txtQuality = findViewById(R.id.txtQuality)
        txtFresh = findViewById(R.id.txtFresh)
        txtHygienic = findViewById(R.id.txtHygienic)
        txtWorthPrice = findViewById(R.id.txtWorthPrice)
        txtTooOily = findViewById(R.id.txtTooOily)
        txtTooSpicy = findViewById(R.id.txtTooSpicy)
        txtColdFood = findViewById(R.id.txtColdFood)
        txtHygieneIssue = findViewById(R.id.txtHygieneIssue)
        txtReviews = findViewById(R.id.txtReviews)

        val foodName = intent.getStringExtra("foodName") ?: "Food"
        txtFoodName.text = foodName

        val database = FirebaseDatabase.getInstance(
            "https://campusbites-8e948-default-rtdb.asia-southeast1.firebasedatabase.app"
        ).reference

        database.child("Reviews").child(foodName)
            .addValueEventListener(object : ValueEventListener {

                override fun onDataChange(snapshot: DataSnapshot) {

                    var totalRating = 0f
                    var totalReviews = 0

                    var fresh = 0
                    var hygienic = 0
                    var worth = 0

                    var oily = 0
                    var spicy = 0
                    var cold = 0
                    var hygieneIssue = 0

                    val reviewsText = StringBuilder()

                    for (child in snapshot.children) {

                        val review = child.getValue(Review::class.java) ?: continue

                        totalReviews++
                        totalRating += review.rating

                        if (review.fresh) fresh++
                        if (review.hygienic) hygienic++
                        if (review.worthPrice) worth++

                        if (review.tooOily) oily++
                        if (review.tooSpicy) spicy++
                        if (review.coldFood) cold++
                        if (review.hygieneIssue) hygieneIssue++

                        reviewsText.append("⭐ ${review.rating}/5\n")
                        reviewsText.append("${review.review}\n\n")
                    }

                    if (totalReviews > 0) {

                        val avg = totalRating / totalReviews

                        txtAverageRating.text =
                            "⭐ Average Rating : %.1f".format(avg)

                        val freshPercent = fresh * 100 / totalReviews
                        val hygienicPercent = hygienic * 100 / totalReviews
                        val worthPercent = worth * 100 / totalReviews

                        val oilyPercent = oily * 100 / totalReviews
                        val spicyPercent = spicy * 100 / totalReviews
                        val coldPercent = cold * 100 / totalReviews
                        val hygieneIssuePercent = hygieneIssue * 100 / totalReviews

                        val quality =
                            (freshPercent + hygienicPercent + worthPercent) / 3

                        txtQuality.text = "📊 Food Quality Score : $quality%"

                        txtFresh.text = "✅ Fresh : $freshPercent%"
                        txtHygienic.text = "✅ Hygienic : $hygienicPercent%"
                        txtWorthPrice.text = "✅ Worth Price : $worthPercent%"

                        txtTooOily.text = "⚠ Too Oily : $oilyPercent%"
                        txtTooSpicy.text = "⚠ Too Spicy : $spicyPercent%"
                        txtColdFood.text = "⚠ Cold Food : $coldPercent%"
                        txtHygieneIssue.text = "⚠ Hygiene Issue : $hygieneIssuePercent%"

                        txtReviews.text = reviewsText.toString()

                    } else {

                        txtAverageRating.text = "⭐ Average Rating : 0.0"
                        txtQuality.text = "📊 Food Quality Score : 0%"

                        txtFresh.text = "✅ Fresh : 0%"
                        txtHygienic.text = "✅ Hygienic : 0%"
                        txtWorthPrice.text = "✅ Worth Price : 0%"

                        txtTooOily.text = "⚠ Too Oily : 0%"
                        txtTooSpicy.text = "⚠ Too Spicy : 0%"
                        txtColdFood.text = "⚠ Cold Food : 0%"
                        txtHygieneIssue.text = "⚠ Hygiene Issue : 0%"

                        txtReviews.text = "No reviews yet."

                    }
                }

                override fun onCancelled(error: DatabaseError) {
                }
            })
    }
}