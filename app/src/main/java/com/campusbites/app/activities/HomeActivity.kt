package com.campusbites.app.activities

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.campusbites.app.R
import com.campusbites.app.models.Review
import com.google.firebase.database.*

class HomeActivity : AppCompatActivity() {

    private lateinit var txtHighestFood: TextView
    private lateinit var txtHighestQuality: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        // Food Buttons
        openFood(R.id.btnMomos, "Veg Momos")
        openFood(R.id.btnPaneerRoll, "Paneer Roll")
        openFood(R.id.btnBurger, "Veg Burger")
        openFood(R.id.btnPizza, "Veg Pizza")
        openFood(R.id.btnPavBhaji, "Pav Bhaji")
        openFood(R.id.btnCholeBhature, "Chole Bhature")
        openFood(R.id.btnRajmaChawal, "Rajma Chawal")
        openFood(R.id.btnCholeChawal, "Chole Chawal")
        openFood(R.id.btnThali, "Veg Thali")
        openFood(R.id.btnSamosa, "Samosa")
        openFood(R.id.btnTea, "Tea")
        openFood(R.id.btnCoffee, "Cold Coffee")

        // Profile Button
        val txtViewProfile = findViewById<TextView>(R.id.txtViewProfile)

        txtViewProfile.setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }

        txtHighestFood = findViewById(R.id.txtHighestFood)
        txtHighestQuality = findViewById(R.id.txtHighestQuality)

        loadHighestRatedFood()
    }

    private fun openFood(buttonId: Int, foodName: String) {

        findViewById<Button>(buttonId).setOnClickListener {

            val intent = Intent(this, FoodDetailsActivity::class.java)
            intent.putExtra("foodName", foodName)
            startActivity(intent)
        }
    }

    private fun loadHighestRatedFood() {

        val database = FirebaseDatabase.getInstance(
            "https://campusbites-8e948-default-rtdb.asia-southeast1.firebasedatabase.app"
        ).reference

        database.child("Reviews")
            .addListenerForSingleValueEvent(object : ValueEventListener {

                override fun onDataChange(snapshot: DataSnapshot) {

                    var highestFood = "No Reviews"
                    var highestRating = 0f
                    var highestQuality = 0

                    for (foodSnapshot in snapshot.children) {

                        val foodName = foodSnapshot.key ?: continue

                        var totalRating = 0f
                        var totalReviews = 0

                        var fresh = 0
                        var hygienic = 0
                        var worth = 0

                        for (reviewSnapshot in foodSnapshot.children) {

                            val review =
                                reviewSnapshot.getValue(Review::class.java)
                                    ?: continue

                            totalReviews++
                            totalRating += review.rating

                            if (review.fresh) fresh++
                            if (review.hygienic) hygienic++
                            if (review.worthPrice) worth++
                        }

                        if (totalReviews > 0) {

                            val average = totalRating / totalReviews

                            val freshPercent = fresh * 100 / totalReviews
                            val hygienicPercent = hygienic * 100 / totalReviews
                            val worthPercent = worth * 100 / totalReviews

                            val quality =
                                (freshPercent + hygienicPercent + worthPercent) / 3

                            if (average > highestRating) {

                                highestRating = average
                                highestFood = foodName
                                highestQuality = quality

                            }
                        }
                    }

                    txtHighestFood.text =
                        "🏆 $highestFood ⭐ %.1f".format(highestRating)

                    txtHighestQuality.text =
                        "Food Quality Score : $highestQuality%"
                }

                override fun onCancelled(error: DatabaseError) {
                }
            })
    }
}