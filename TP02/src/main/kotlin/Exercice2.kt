// Exercice 2 : table de multiplication
fun afficherTable(n: Int, decroissant: Boolean = false) {
    val plage = if (decroissant) 10 downTo 1 else 1..10
    for (i in plage) {
        // toLong() évite un dépassement si n est très grand
        println("$n x $i = ${n.toLong() * i}")
    }
}

fun main() {
    print("Nombre : ")
    val n = readln().toIntOrNull() ?: return

    afficherTable(n)
    println()
    afficherTable(n, decroissant = true)
}
