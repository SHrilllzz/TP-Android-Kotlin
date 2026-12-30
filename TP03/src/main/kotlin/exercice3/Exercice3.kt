package exercice3

// Exercice 3 : héritage et polymorphisme
// open : la classe et la méthode peuvent être redéfinies
open class Personne(val nom: String) {
    open fun presentation(): String = nom
}

class Etudiant(nom: String, val filiere: String) : Personne(nom) {
    override fun presentation(): String =
        super.presentation() + " — Étudiant : $filiere"
}

class Formateur(nom: String, val specialite: String) : Personne(nom) {
    override fun presentation(): String =
        super.presentation() + " — Formateur : $specialite"
}

fun main() {
    val personnes: List<Personne> = listOf(
        Etudiant("Salma", "CI 2"),
        Formateur("Yassine", "Informatique")
    )

    // Chaque objet utilise sa propre version de presentation()
    for (personne in personnes) {
        println(personne.presentation())
    }
}
