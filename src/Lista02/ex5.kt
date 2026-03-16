package Lista02

interface FormaGeometrica {
    fun calcularArea(): Double
}

class Retangulo(val base: Double, val altura: Double) : FormaGeometrica {
    override fun calcularArea(): Double {
        return base * altura
    }
}

class Circulo(val raio: Double) : FormaGeometrica {
    override fun calcularArea(): Double {
        return Math.PI * raio * raio
    }
}

fun main() {
    val formas: List<FormaGeometrica> = listOf(
        Retangulo(4.0, 5.0),
        Circulo(3.0)
    )

    formas.forEach {
        println("Área: ${it.calcularArea()}")
    }
}