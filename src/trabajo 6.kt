package app

fun main() {
    println("Ingresa un numero")
    val num: Int = readLine()?.toInt()!!

    val mayorDeEdad: Boolean = num == 100
    if (num == 100) {
        println("Es igual a 100")
    } else {
        println("No es igual a 100")
    }
}
