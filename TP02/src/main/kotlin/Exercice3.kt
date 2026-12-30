// Exercice 3 : statistiques sur 5 notes
fun moyenne(notes: DoubleArray): Double {
    var somme = 0.0
    for (note in notes) {
        somme += note
    }
    return somme / notes.size
}

fun main() {
    val notes = DoubleArray(5)

    for (i in notes.indices) {
        print("Note ${i + 1} : ")
        var saisie = readln().toDoubleOrNull()

        // On redemande tant que la note n'est pas entre 0 et 20
        while (saisie == null || saisie !in 0.0..20.0) {
            println("Note invalide")
            print("Note ${i + 1} : ")
            saisie = readln().toDoubleOrNull()
        }
        notes[i] = saisie
    }

    var admis = 0
    for (note in notes) {
        if (note >= 10) admis++
    }

    println("Moyenne : ${moyenne(notes)}")
    println("Admis : $admis / ${notes.size}")
}
