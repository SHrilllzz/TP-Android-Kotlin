package com.example.tp08

import android.os.Bundle
import android.util.Patterns
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var editNom: EditText
    private lateinit var editEmail: EditText
    private lateinit var spinnerFiliere: Spinner
    private lateinit var radioModalite: RadioGroup
    private lateinit var checkConditions: CheckBox

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        editNom = findViewById(R.id.editNom)
        editEmail = findViewById(R.id.editEmail)
        spinnerFiliere = findViewById(R.id.spinnerFiliere)
        radioModalite = findViewById(R.id.radioModalite)
        checkConditions = findViewById(R.id.checkConditions)

        // L'adapter fournit les filières au Spinner
        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            listOf("CI 1", "CI 2", "CI 3")
        )
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerFiliere.adapter = adapter

        findViewById<Button>(R.id.btnValider).setOnClickListener { valider() }
    }

    private fun valider() {
        val nom = editNom.text.toString().trim()
        val email = editEmail.text.toString().trim()

        // À chaque erreur, on affiche le message et on s'arrête
        if (nom.isEmpty()) {
            editNom.error = "Nom obligatoire"
            editNom.requestFocus()
            return
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            editEmail.error = "E-mail invalide"
            editEmail.requestFocus()
            return
        }

        // checkedRadioButtonId vaut -1 si rien n'est choisi
        val idModalite = radioModalite.checkedRadioButtonId
        if (idModalite == -1 || !checkConditions.isChecked) {
            Toast.makeText(
                this,
                "Choisir une modalité et accepter les conditions",
                Toast.LENGTH_LONG
            ).show()
            return
        }

        val filiere = spinnerFiliere.selectedItem.toString()
        val modalite = findViewById<RadioButton>(idModalite).text

        AlertDialog.Builder(this)
            .setTitle("Inscription validée")
            .setMessage("Nom : $nom\nE-mail : $email\nFilière : $filiere\nModalité : $modalite")
            .setPositiveButton("OK", null)
            .show()
    }
}
