package com.campusbites.app.activities

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.campusbites.app.R
import com.google.firebase.auth.FirebaseAuth

class LoginActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        auth = FirebaseAuth.getInstance()

        val etRoll = findViewById<EditText>(R.id.etRoll)
        val etPassword = findViewById<EditText>(R.id.etPassword)

        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val btnRegister = findViewById<Button>(R.id.btnRegister)

        val txtGuest = findViewById<TextView>(R.id.txtGuest)

        btnRegister.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }

        btnLogin.setOnClickListener {

            val roll = etRoll.text.toString().trim()
            val password = etPassword.text.toString().trim()

            if (roll.isEmpty() || password.isEmpty()) {

                Toast.makeText(
                    this,
                    "Enter Roll Number and Password",
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

            val firebaseRoll = roll.replace("/", "_")
            val email = "$firebaseRoll@campusbites.edu"

            auth.signInWithEmailAndPassword(email, password)
                .addOnCompleteListener(this) { task ->

                    if (task.isSuccessful()) {

                        Toast.makeText(
                            this,
                            "Login Successful",
                            Toast.LENGTH_SHORT
                        ).show()

                        startActivity(Intent(this, HomeActivity::class.java))
                        finish()

                    } else {

                        Toast.makeText(
                            this,
                            task.exception?.message,
                            Toast.LENGTH_LONG
                        ).show()

                    }

                }

        }

        txtGuest.setOnClickListener {

            Toast.makeText(
                this,
                "Guest Mode",
                Toast.LENGTH_SHORT
            ).show()

        }

    }

}