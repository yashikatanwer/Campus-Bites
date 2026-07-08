package com.campusbites.app.activities

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.campusbites.app.R
import com.google.firebase.auth.FirebaseAuth

class ProfileActivity : AppCompatActivity() {

    private lateinit var txtName: TextView
    private lateinit var txtRoll: TextView
    private lateinit var btnLogout: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        txtName = findViewById(R.id.txtName)
        txtRoll = findViewById(R.id.txtRoll)
        btnLogout = findViewById(R.id.btnLogout)

        val user = FirebaseAuth.getInstance().currentUser

        if (user != null) {
            txtRoll.text = user.email
            txtName.text = "CampusBites Student"
        }

        btnLogout.setOnClickListener {

            FirebaseAuth.getInstance().signOut()

            startActivity(Intent(this, LoginActivity::class.java))
            finishAffinity()

        }
    }
}