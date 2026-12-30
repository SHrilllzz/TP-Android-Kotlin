package com.example.tp04

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

// Écran de démarrage : il ouvre les interfaces des TP Android
class AccueilActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_accueil)

        // Intent explicite : on nomme l'activité à ouvrir
        findViewById<Button>(R.id.btnTp04).setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
        }

        findViewById<Button>(R.id.btnTp05).setOnClickListener {
            startActivity(Intent(this, Tp05Activity::class.java))
        }
    }
}
