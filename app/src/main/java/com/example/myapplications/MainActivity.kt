package com.example.myapplications

import android.os.Bundle
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val tvProfile = findViewById<TextView>(R.id.tvProfile)
        tvProfile.setOnClickListener {
            Toast.makeText(this, "Opening Profile Settings...", Toast.LENGTH_SHORT).show()
        }

        val rows = mapOf(
            R.id.row1 to "Luna Valeria: Pilot G tech 0.4",
            R.id.row2 to "Ashianna Kim Fernandez: Valeria small claw clip",
            R.id.row3 to "Amora Elyse Ledezma: Atomic Habits book",
            R.id.row4 to "Sebastian Vincent Camero: Grey face towel",
            R.id.row5 to "Samantha Maureen Vera: Cartier classic love bracelet",
            R.id.row6 to "Avianna Rye Diaz: Pilot G tech 0.4"
        )

        for ((rowId, info) in rows) {
            findViewById<View>(rowId).setOnClickListener {
                Toast.makeText(this, "Clicked Item: $info", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
