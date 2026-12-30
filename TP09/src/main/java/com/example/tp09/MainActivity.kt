package com.example.tp09

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editNom = findViewById<EditText>(R.id.editNom)

        findViewById<Button>(R.id.btnOuvrir).setOnClickListener {
            val nom = editNom.text.toString().trim()

            if (nom.isEmpty()) {
                editNom.error = "Nom obligatoire"
            } else {
                // putExtra envoie le nom à l'autre écran avec la clé "nom"
                val intent = Intent(this, ProfilActivity::class.java)
                intent.putExtra("nom", nom)
                startActivity(intent)
            }
        }
    }

    // Cycle de vie : à observer dans Logcat avec le filtre TP09
    override fun onStart() {
        super.onStart()
        Log.d("TP09", "onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.d("TP09", "onResume")
    }

    override fun onPause() {
        Log.d("TP09", "onPause")
        super.onPause()
    }

    override fun onStop() {
        Log.d("TP09", "onStop")
        super.onStop()
    }
}
