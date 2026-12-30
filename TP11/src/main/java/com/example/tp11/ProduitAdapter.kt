package com.example.tp11

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

// onClick : action à exécuter quand on touche un produit
class ProduitAdapter(
    private val produits: List<Produit>,
    private val onClick: (Produit) -> Unit
) : RecyclerView.Adapter<ProduitAdapter.ProduitHolder>() {

    class ProduitHolder(view: View) : RecyclerView.ViewHolder(view) {
        val txtNom: TextView = view.findViewById(R.id.txtNom)
        val txtPrix: TextView = view.findViewById(R.id.txtPrix)
    }

    // Crée une ligne vide
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProduitHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_produit, parent, false)
        return ProduitHolder(view)
    }

    // Remplit la ligne avec le produit de cette position
    override fun onBindViewHolder(holder: ProduitHolder, position: Int) {
        val produit = produits[position]
        holder.txtNom.text = produit.nom
        holder.txtPrix.text = "${produit.prix} DH"
        holder.itemView.setOnClickListener { onClick(produit) }
    }

    override fun getItemCount(): Int = produits.size
}
