package com.example.myapplications

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class WelcomeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.welcome_login)

        val btnLogin = findViewById<Button>(R.id.btnLogin)
        btnLogin.setOnClickListener {
            Toast.makeText(this, "Login Successful!", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, MainFeatureActivity::class.java)
            startActivity(intent)
        }

        val tvForgotPassword = findViewById<TextView>(R.id.tvForgotPassword)
        tvForgotPassword.setOnClickListener {
            Toast.makeText(this, "Password reset instructions sent to email.", Toast.LENGTH_LONG).show()
        }

        val tvRegister = findViewById<TextView>(R.id.tvRegister)
        tvRegister.setOnClickListener {
            Toast.makeText(this, "Opening Registration...", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, MainFeatureActivity::class.java)
            startActivity(intent)
        }

        val layoutQrLogin = findViewById<View>(R.id.layoutQrLogin)
        layoutQrLogin.setOnClickListener {
            Toast.makeText(this, "QR Code Scanner Activated", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, MainFeatureActivity::class.java)
            startActivity(intent)
        }

        val tvPasskey = findViewById<TextView>(R.id.tvPasskey)
        tvPasskey.setOnClickListener {
            Toast.makeText(this, "Passkey Authentication Initiated", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, MainFeatureActivity::class.java)
            startActivity(intent)
        }
    }
}
