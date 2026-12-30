package com.example.tp09

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ProfilActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profil)

        // Si l'extra est absent, on affiche « Étudiant »
        val nom = intent.getStringExtra("nom") ?: "Étudiant"
        findViewById<TextView>(R.id.txtBienvenue).text = "Bienvenue, $nom"

        // finish() ferme cet écran et revient au formulaire
        findViewById<Button>(R.id.btnRetour).setOnClickListener { finish() }
    }
}
