package com.example.tp04

import android.os.Bundle
import android.util.Log
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // On récupère le TextView par son id, puis on change son texte
        val txtNom = findViewById<TextView>(R.id.txtNom)
        txtNom.text = nomComplet("Salma", "Alami")

        // Message visible dans Logcat avec le filtre TP04
        Log.d("TP04", "Carte affichée")
    }

    private fun nomComplet(prenom: String, nom: String): String = "$prenom $nom"
}
