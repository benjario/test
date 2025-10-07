package app

fun main() {
    println("Ingresa tu edad")
    val edad: Int = readLine()?.toInt()!!

    val mayorDeEdad: Boolean = edad >= 18

    println("edad: $edad. eres mayor de edad?: $mayorDeEdad")
}
