package com.example.tp10

import android.os.Bundle
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val groupes = listOf(
            Groupe("CI 1", 28),
            Groupe("CI 2", 26),
            Groupe("CI 3", 24)
        )

        val groupesView = findViewById<ListView>(R.id.groupesView)

        // Étape 2, liste simple, remplacée ensuite par GroupeAdapter :
        // groupesView.adapter = ArrayAdapter(
        //     this, android.R.layout.simple_list_item_1, listOf("CI 1", "CI 2", "CI 3")
        // )
        groupesView.adapter = GroupeAdapter(this, groupes)

        // position : numéro de la ligne cliquée
        groupesView.setOnItemClickListener { _, _, position, _ ->
            Toast.makeText(this, "Groupe ${groupes[position].code}", Toast.LENGTH_SHORT).show()
        }
    }
}
