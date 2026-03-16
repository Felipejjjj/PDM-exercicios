package Lista01

fun main(){

    val nomes = mutableListOf<String>()

    while (true) {
        print("Digite um nome (ou 'fim' para encerrar): ")
        val entrada = readLine()

        if (entrada == "fim") break
        if (entrada != null) {
            nomes.add(entrada)
        }
    }

    println("Nomes que começam com B:")

    nomes.filter { it.startsWith("B") }.forEach { println(it) }
}
