import kotlin.math.sqrt

fun calc() {
    var exit: Boolean = false

    while(!exit) {
        println("Ingrese algún valor de los siguientes:")
        println("Si desea sumar dos números, escriba: +")
        println("Si desea restar dos números, escriba: -")
        println("Si desea restar dos números, escriba: *")
        println("Si desea restar dos números, escriba: /")
        println("Si desea restar dos números, escriba: sqrt")
        println("Si desea terminar el programa, escriba: x")
        val operacion: String = readLine()!!

        if(operacion == "+") {
            println("Ingresar el primer número")
            val num1: Double = readLine()?.toDouble()!!

            println("Ingresar el segundo número")
            val num2: Double = readLine()?.toDouble()!!

            val suma: Double = suma(num1, num2)
            println("El resultado de la operación $operacion es: $suma")
        } else if(operacion == "-") {
            println("Ingresar el primer número")
            val num1: Double = readLine()?.toDouble()!!

            println("Ingresar el segundo número")
            val num2: Double = readLine()?.toDouble()!!

            val resta: Double = resta(num1, num2)
            println("El resultado de la operación $operacion es: $resta")
        } else if(operacion == "sqrt") {
            println("Ingresar el numero")
            var num1: Double = readLine()?.toDouble()!!
            if (num1 < 0) {
                var e: Boolean = false
                while (!e) {
                    println("Por favor, ingresa un numero positivo")
                    num1 = readLine()?.toDouble()!!
                    if (num1 > 0) {
                        e = true
                    }
                }
            }
            val raizCuadrada = sqrt(num1)
            println("El resultado de la operación: $operacion es: $raizCuadrada")
        }
        else if(operacion == "*"){
            println("Ingresar el primer número")
            val num1: Double = readLine()?.toDouble()!!

            println("Ingresar el segundo número")
            val num2: Double = readLine()?.toDouble()!!

            val multi: Double = multi(num1, num2)
            println("El resultado de la operación $operacion es: $multi")
        }
        else if(operacion == "/"){
            println("Ingresar el primer número")
            val num1: Double = readLine()?.toDouble()!!

            println("Ingresar el segundo número")
            val num2: Double = readLine()?.toDouble()!!

            val divi: Double = divi(num1, num2)
            println("El resultado de la operación $operacion es: $divi")
        }

        if(operacion == "x") {
            exit = true
        }
    }
}

fun divi(num1: Double, num2: Double): Double {
    return num1 / num2
}

fun multi(num1: Double, num2: Double): Double {
    return num1 * num2
}

fun resta(num1: Double, num2: Double): Double {
    return num1 - num2
}

fun suma(num1: Double, num2: Double): Double {
    return num1 + num2
}