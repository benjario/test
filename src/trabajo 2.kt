package app

fun main() {
    println("ingresar palabra:")
    val frase1: String = readLine()?.toString()!!

    println("ingresar otra palabra:")
    val frase2: String = readLine()?.toString()!!


    if (frase1 == frase2) {
        println("Son iguales")
    } else{
        println("No son iguales")
    }
}