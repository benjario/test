package app

fun main() {
    println("ingrese una palabra: ")
    val frase: String = readLine()!!
    val fraseDesglosada: CharArray = frase.toCharArray() // toBoolean() toDouble()
    println(fraseDesglosada.asList())
    println("Tamaño de la frase: ${fraseDesglosada.size}")
}