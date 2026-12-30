package exercice2

// Exercice 2 : compte bancaire et encapsulation
class Compte(val titulaire: String, initial: Double) {

    // Lisible partout, modifiable seulement dans la classe
    var solde: Double = initial
        private set

    fun deposer(montant: Double) {
        if (montant > 0 && montant.isFinite()) {
            solde += montant
        }
    }

    fun retirer(montant: Double): Boolean {
        if (montant <= 0 || !montant.isFinite() || montant > solde) {
            return false
        }
        solde -= montant
        return true
    }
}

fun main() {
    val compte = Compte("Salma Alami", 1000.0)

    compte.deposer(200.0)
    compte.retirer(300.0)
    println("Solde de ${compte.titulaire} : ${compte.solde} DH")

    if (compte.retirer(1000.0)) {
        println("Retrait de 1000.0 DH accepté")
    } else {
        println("Retrait de 1000.0 DH refusé")
    }
    println("Solde final : ${compte.solde} DH")
}
