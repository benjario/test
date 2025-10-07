package app

fun main(){
    var añoActual: Int = 2025
println("ingrese su edad:")
    val age: Int = readLine()?.toInt()!!
    val birthAge: Int = añoActual - age
    println("naciste en el año $birthAge")
}