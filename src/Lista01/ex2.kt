package Lista01

fun lerIdade(idade: Int){
    when{
        idade < 0 -> print("idade inválida")
        idade <= 13 -> print("criança")
        idade >= 14 && idade <=17 -> print("adolescente")
        idade >=18 && idade <=59 -> print("adulto")
        else -> print("idoso")
    }
}
fun main(){
    lerIdade(18)
    lerIdade(12)
    lerIdade(60)
}