// Exercice 2 : facture
fun main() {
    print("Nom du produit : ")
    val produit = readln()

    // toDoubleOrNull() renvoie null si la saisie n'est pas un nombre
    print("Prix : ")
    val prix = readln().toDoubleOrNull()

    print("Quantité : ")
    val quantite = readln().toIntOrNull()

    if (prix == null || quantite == null || prix <= 0 || quantite <= 0) {
        println("Saisie incorrecte")
        return
    }

    val ht = prix * quantite
    val tva = ht * 0.20
    val ttc = ht + tva

    println("Produit : $produit")
    println("HT : $ht DH")
    println("TVA : $tva DH")
    println("TTC : $ttc DH")
}
