// Exercice 1 : mention
fun mention(note: Double): String = when {
    note >= 16 -> "Très bien"
    note >= 12 -> "Bien"
    note >= 10 -> "Passable"
    else -> "Ajourné"
}

fun main() {
    print("Note : ")
    val note = readln().toDoubleOrNull()

    if (note == null || note !in 0.0..20.0) {
        println("Note invalide")
        return
    }

    println("Mention : ${mention(note)}")
}
