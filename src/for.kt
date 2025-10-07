fun main() {
    val historial = mutableListOf<String>()

    println("Bienvenido a la Calculadora en Kotlin")

    var continuar = true
    while (continuar) {
        println(
            """
            |Seleccione una operación:
            | + : Suma
            | - : Resta
            | * : Multiplicación
            | / : División
            | ^ : Potencia
            | % : Módulo
            | sqrt : Raíz Cuadrada
            | salir : Salir del programa
        """.trimMargin()
        )
        print("Ingrese la operación: ")
        val operacion = readLine()?.trim()

        when (operacion) {
            "+", "-", "*", "/", "^", "%" -> {
                val num1 = leerNumero("Ingrese el primer número: ") ?: continue
                val num2 = leerNumero("Ingrese el segundo número: ") ?: continue

                val resultado = when (operacion) {
                    "+" -> num1 + num2
                    "-" -> num1 - num2
                    "*" -> num1 * num2
                    "/" -> {
                        if (num2 == 0.0) {
                            println("Error: No se puede dividir por cero.")
                            continue
                        } else num1 / num2
                    }
                    "^" -> Math.pow(num1, num2)
                    "%" -> {
                        if (num2 == 0.0) {
                            println("Error: No se puede calcular módulo con divisor cero.")
                            continue
                        } else num1 % num2
                    }
                    else -> Double.NaN
                }

                if (resultado.isFinite()) {
                    println("Resultado: $resultado")
                    historial.add("$num1 $operacion $num2 = $resultado")
                } else {
                    println("Resultado inválido.")
                }
            }

            "sqrt" -> {
                val num = leerNumero("Ingrese el número: ") ?: continue
                if (num < 0) {
                    println("Error: No se puede calcular la raíz cuadrada de un número negativo.")
                    continue
                }
                val resultado = kotlin.math.sqrt(num)
                println("Resultado: $resultado")
                historial.add("sqrt($num) = $resultado")
            }

            "salir" -> {
                continuar = false
            }

            else -> {
                println("Operación no válida. Intente nuevamente.")
            }
        }
    }

    println("\nHistorial de operaciones:")
    if (historial.isEmpty()) {
        println("No se realizaron operaciones.")
    } else {
        historial.forEach { println(it) }
    }

    println("¡Gracias por usar la calculadora!")
}

// Función para leer un número con validación
fun leerNumero(mensaje: String): Double? {
    print(mensaje)
    val input = readLine()
    return try {
        input?.toDouble()
    } catch (e: NumberFormatException) {
        println("Entrada inválida. Asegúrese de ingresar un número válido.")
        null
    }
}