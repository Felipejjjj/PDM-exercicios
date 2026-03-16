package Lista01

fun encontrarPosicoes(valor: Int, matriz: Array<IntArray>) {
    for (i in matriz.indices) {
        for (j in matriz[i].indices) {
            if (matriz[i][j] == valor) {
                println("Valor encontrado na posição [$i][$j]")
            }
        }
    }
}

fun main() {
    val matriz = arrayOf(
        intArrayOf(3, 8, 2),
        intArrayOf(5, 8, 1),
        intArrayOf(9, 4, 8)
    )

    val maior = maiorValor(matriz)
    println("Maior valor: $maior")

    encontrarPosicoes(maior, matriz)
}