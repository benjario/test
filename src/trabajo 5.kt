package app

fun main() {
    println("ingresar caracter:")
    val char1: Char = readLine()?.toCharArray()!!.first()

    println("ingresar otro caracter:")
    val char2: Char = readLine()?.toCharArray()!!.first()

    if (char1 == char2) {
        println("Son iguales")
    } else {
        println("No son iguales")
    }
}
