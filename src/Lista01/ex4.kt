package Lista01

fun maiorValor(matriz: Array<IntArray>): Int {
    var maior = matriz[0][0]

    for (linha in matriz) {
        for (valor in linha) {
            if (valor > maior) {
                maior = valor
            }
        }
    }

    return maior
}

fun main() {
    val matriz = arrayOf(
        intArrayOf(3, 8, 2),
        intArrayOf(5, 12, 1),
        intArrayOf(9, 4, 7)
    )

    val resultado = maiorValor(matriz)
    println("O maior valor da matriz é: $resultado")
}