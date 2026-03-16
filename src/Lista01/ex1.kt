package Lista01

fun verificarNumero(numero: Int): String =
    if (numero > 0) {
        "Positivo"
    } else if (numero < 0) {
        "Negativo"
    } else {
        "Zero"
    }

fun main() {
    println(verificarNumero(10))
    println(verificarNumero(-5))
    println(verificarNumero(0))
}

