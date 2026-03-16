package Lista01

//Questão 3
fun contarOcorrencia (valor: Any, lista: List<Any>): Int{
    var contador = 0

    for (item in lista){
        if (item == valor){
            contador++
        }
    }
    return contador

}

fun main(){
    val lista1 = listOf(10, "pedro", true, 10, 20, false)

    val teste1 = contarOcorrencia(10, lista1)
    print("o valor repetiu $teste1 vezes")
}