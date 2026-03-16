package Lista02

class ContaBancaria(val numero: Int, val titular: String, saldoInicial: Double) {

    var saldo: Double = saldoInicial
        private set

    init {
        if (saldoInicial < 0) {
            throw IllegalArgumentException("Saldo inicial inválido.")
        }
        totalContas++
    }

    fun depositar(valor: Double) {
        if (valor <= 0) {
            throw IllegalArgumentException("Valor de depósito inválido.")
        }
        saldo += valor
    }

    fun sacar(valor: Double) {
        if (valor <= 0) {
            throw IllegalArgumentException("Valor de saque inválido.")
        }
        if (valor > saldo) {
            throw IllegalArgumentException("Saldo insuficiente.")
        }
        saldo -= valor
    }

    companion object {
        private var totalContas: Int = 0

        fun mostrarTotalContas() {
            println("Total de contas criadas: $totalContas")
        }
    }
}

fun main() {
    val conta1 = ContaBancaria(1, "Pedro", 1000.0)
    val conta2 = ContaBancaria(2, "Ana", 500.0)

    conta1.depositar(200.0)
    conta1.sacar(300.0)

    conta2.depositar(500.0)

    println("Saldo conta1: ${conta1.saldo}")
    println("Saldo conta2: ${conta2.saldo}")
    ContaBancaria.mostrarTotalContas()
}