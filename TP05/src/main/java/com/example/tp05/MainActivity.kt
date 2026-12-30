package com.example.tp05

import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    // Liste fixe, donc val
    private val rubriques = listOf("Étudiants", "Groupes", "Notes", "Absences")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Les boutons restent statiques dans ce TP
        Log.d("TP05", "Rubriques : ${rubriques.joinToString()}")
    }
}
