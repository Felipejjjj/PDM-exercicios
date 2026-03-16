package Lista02

open class Veiculo(val marca: String, val modelo: String) {

    open fun exibirInfo() {
        println("Marca: $marca | Modelo: $modelo")
    }
}

class Carro(
    marca: String,
    modelo: String,
    val quantidadePortas: Int
) : Veiculo(marca, modelo) {

    override fun exibirInfo() {
        println("Marca: $marca | Modelo: $modelo | Portas: $quantidadePortas")
    }
}

fun exibirDados(veiculo: Veiculo) {
    veiculo.exibirInfo()
}

fun main() {
    val veiculo = Veiculo("Honda", "CG")
    val carro = Carro("Toyota", "Corolla", 4)

    exibirDados(veiculo)
    exibirDados(carro) // Polimorfismo
}