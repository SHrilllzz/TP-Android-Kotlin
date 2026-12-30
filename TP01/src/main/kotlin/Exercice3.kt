// Exercice 3 : conversion Celsius vers Fahrenheit
fun main() {
    print("Température en °C : ")
    val celsius = readln().toDoubleOrNull()

    if (celsius == null || !celsius.isFinite()) {
        println("Saisie incorrecte")
        return
    }

    // 9.0 et 5.0 évitent la division entière
    val fahrenheit = celsius * 9.0 / 5.0 + 32
    println("$celsius °C = $fahrenheit °F")
}
