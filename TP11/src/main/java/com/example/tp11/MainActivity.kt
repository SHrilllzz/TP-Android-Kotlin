package com.example.tp11

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val produits = listOf(
            Produit(1, "Clavier", 150.0),
            Produit(2, "Souris", 80.0),
            Produit(3, "Écran", 1200.0),
            Produit(4, "Casque", 200.0)
        )

        val produitsView = findViewById<RecyclerView>(R.id.produitsView)

        // LayoutManager : disposition des lignes, ici une liste verticale
        produitsView.layoutManager = LinearLayoutManager(this)
        produitsView.adapter = ProduitAdapter(produits) { produit ->
            Toast.makeText(this, "${produit.nom} : ${produit.prix} DH", Toast.LENGTH_SHORT).show()
        }
    }
}
