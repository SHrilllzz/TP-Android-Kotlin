package com.example.tp10

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.TextView

// Transforme chaque Groupe en une ligne de la ListView
class GroupeAdapter(
    private val context: Context,
    private val groupes: List<Groupe>
) : BaseAdapter() {

    // Garde les TextView d'une ligne pour ne pas les rechercher à chaque fois
    private class Holder(val txtCode: TextView, val txtEffectif: TextView)

    override fun getCount(): Int = groupes.size

    override fun getItem(position: Int): Groupe = groupes[position]

    override fun getItemId(position: Int): Long = position.toLong()

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val ligne: View
        val holder: Holder

        if (convertView == null) {
            // Aucune ligne à réutiliser : on en crée une
            ligne = LayoutInflater.from(context).inflate(R.layout.item_groupe, parent, false)
            holder = Holder(
                ligne.findViewById(R.id.txtCode),
                ligne.findViewById(R.id.txtEffectif)
            )
            ligne.tag = holder
        } else {
            // On réutilise une ligne sortie de l'écran
            ligne = convertView
            holder = ligne.tag as Holder
        }

        val groupe = getItem(position)
        holder.txtCode.text = groupe.code
        holder.txtEffectif.text = "Effectif : ${groupe.effectif}"
        return ligne
    }
}
