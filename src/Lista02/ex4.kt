package Lista02

abstract class Funcionario(val nome: String, val salarioBase: Double) {

    abstract fun calcularSalario(): Double
}

class Gerente(
    nome: String,
    salarioBase: Double,
    val bonus: Double
) : Funcionario(nome, salarioBase) {

    override fun calcularSalario(): Double {
        return salarioBase + bonus
    }
}

fun main() {
    val gerente = Gerente("Carlos", 5000.0, 2000.0)
    println("Salário total: ${gerente.calcularSalario()}")
}