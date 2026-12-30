package exercice1

// Exercice 1 : classe Etudiant
class Etudiant(val nom: String, val prenom: String, val moyenne: Double) {

    // Constructeur secondaire : sans moyenne, elle vaut 0
    constructor(nom: String, prenom: String) : this(nom, prenom, 0.0)

    init {
        require(moyenne in 0.0..20.0) { "La moyenne doit être entre 0 et 20" }
    }

    fun estAdmis(): Boolean = moyenne >= 10

    fun afficher() {
        val resultat = if (estAdmis()) "Admis" else "Ajourné"
        println("$prenom $nom : $moyenne — $resultat")
    }
}

fun main() {
    val salma = Etudiant("Alami", "Salma", 14.0)
    val ali = Etudiant("Bennani", "Ali")

    salma.afficher()
    ali.afficher()
}
