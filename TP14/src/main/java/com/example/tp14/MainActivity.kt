package com.example.tp14

import android.content.Context
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.io.File
import java.io.IOException

class MainActivity : AppCompatActivity() {

    private lateinit var editNom: EditText
    private lateinit var editNote: EditText
    private lateinit var txtStatut: TextView
    private lateinit var preferences: SharedPreferences

    // Fichier privé de l'application
    private val fichierNote: File
        get() = getFileStreamPath("note.txt")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        editNom = findViewById(R.id.editNom)
        editNote = findViewById(R.id.editNote)
        txtStatut = findViewById(R.id.txtStatut)
        preferences = getSharedPreferences("profil", Context.MODE_PRIVATE)

        restaurer()

        findViewById<Button>(R.id.btnEnregistrer).setOnClickListener { enregistrer() }
        findViewById<Button>(R.id.btnEffacer).setOnClickListener { effacer() }
    }

    // Au démarrage : on relit le nom et la note
    private fun restaurer() {
        editNom.setText(preferences.getString("nom", ""))

        if (fichierNote.exists()) {
            try {
                // use ferme le fichier automatiquement
                val note = openFileInput("note.txt").bufferedReader().use { it.readText() }
                editNote.setText(note)
            } catch (e: IOException) {
                txtStatut.text = "Lecture impossible"
            }
        }
    }

    private fun enregistrer() {
        try {
            openFileOutput("note.txt", Context.MODE_PRIVATE).bufferedWriter().use {
                it.write(editNote.text.toString())
            }
            preferences.edit().putString("nom", editNom.text.toString()).apply()
            // Atteint seulement si l'écriture a réussi
            txtStatut.text = "Enregistré"
        } catch (e: IOException) {
            txtStatut.text = "Écriture impossible"
        }
    }

    private fun effacer() {
        if (fichierNote.exists() && !fichierNote.delete()) {
            txtStatut.text = "Effacement impossible"
            return
        }

        preferences.edit().clear().apply()
        editNom.text.clear()
        editNote.text.clear()
        txtStatut.text = "Effacé"
    }
}
