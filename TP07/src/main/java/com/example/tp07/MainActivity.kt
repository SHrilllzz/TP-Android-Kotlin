package com.example.tp07

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var txtCompteur: TextView
    private var score = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        txtCompteur = findViewById(R.id.txtCompteur)
        val btnPlus = findViewById<Button>(R.id.btnPlus)
        val btnMoins = findViewById<Button>(R.id.btnMoins)
        val btnReset = findViewById<Button>(R.id.btnReset)

        // Après une rotation, on retrouve le score enregistré
        score = savedInstanceState?.getInt("score") ?: 0
        afficherScore()

        btnPlus.setOnClickListener {
            score++
            afficherScore()
        }

        // true : l'événement est consommé, le clic simple ne suit pas
        btnPlus.setOnLongClickListener {
            score += 10
            afficherScore()
            true
        }

        btnMoins.setOnClickListener {
            if (score > 0) score--
            afficherScore()
        }

        btnReset.setOnClickListener {
            score = 0
            afficherScore()
            Toast.makeText(this, "Compteur réinitialisé", Toast.LENGTH_SHORT).show()
        }
    }

    // Appelée avant la destruction de l'écran, par exemple à la rotation
    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt("score", score)
    }

    private fun afficherScore() {
        txtCompteur.text = score.toString()
    }
}
