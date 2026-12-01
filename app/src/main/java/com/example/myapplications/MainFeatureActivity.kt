package com.example.myapplications

import android.content.Intent
import android.os.Bundle
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.cardview.widget.CardView
import androidx.appcompat.app.AppCompatActivity

class MainFeatureActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.main_feature)

        val tvLostItemDescription = findViewById<TextView>(R.id.tvLostItemDescription)
        tvLostItemDescription.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }

        val etSearch = findViewById<EditText>(R.id.etSearch)
        etSearch.setOnEditorActionListener { _, _, _ ->
            val query = etSearch.text.toString()
            Toast.makeText(this, "Searching for: $query", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            true
        }

        val categories = mapOf(
            R.id.cardJackets to "Jackets",
            R.id.cardWallets to "Wallets",
            R.id.cardElectronics to "Electronics",
            R.id.cardTowels to "Towels",
            R.id.cardTumbler to "Tumbler",
            R.id.cardMakeup to "Makeup",
            R.id.cardUmbrella to "Umbrella",
            R.id.cardAccessories to "Accessories"
        )

        for ((cardId, categoryName) in categories) {
            findViewById<CardView>(cardId).setOnClickListener {
                Toast.makeText(this, "Selected Category: $categoryName", Toast.LENGTH_SHORT).show()
                val intent = Intent(this, MainActivity::class.java)
                startActivity(intent)
            }
        }
    }
}
