package Lista01

fun saudar(nome: String?) {
    nome?.let {
        println("Olá, $it!")
    }
}

fun main() {
    saudar("Pedro")
    saudar(null)
    saudar("Felipe")
}