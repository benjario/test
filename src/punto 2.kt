package app

fun main() {
    println("ingresar su edad:")
    val age: Int = readLine()?.toInt()!!

    if (age <= 18)
    {
        println("Pequeño bro es un niño 😂😂")
    } else
    {
        println("Bienvenido, señor.")
    }
}