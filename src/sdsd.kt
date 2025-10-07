package app
fun main()
{
val  empleados: Array<String> = arrayOf("maiola","eros","dario","leandro")

    empleados[0] = "Thiago"
    empleados[1] = "Villarreal"
    empleados[2] = "Martinez"
    empleados[3] = "Lopez"

    println("el primer empleado es ${empleados[0]}")
    println("el segundo empleado es ${empleados[1]}")
    println("el tercer empleado es ${empleados[2]}")
    println("el cuarto empleado es ${empleados[3]}")

    val tamaño: Int = empleados.size

    println("la cantidad de empleados es $tamaño")
}