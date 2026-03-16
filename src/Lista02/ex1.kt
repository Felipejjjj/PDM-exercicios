package Lista02

class Livro(var titulo: String, var autor: String, var anoPublicacao: Int){

    var editora: String? = null

    init {
        val anoAtual = 2026

        if (anoPublicacao <= 0 || anoPublicacao > anoAtual) {
            throw IllegalArgumentException("Data inválida")
        }
    }

    constructor(titulo: String, autor: String, anoPublicacao: Int, editora: String) : this(titulo, autor, anoPublicacao){
        this.editora = editora
    }

    fun fichaBibliografica(){
        if (editora != null) {
            println("${autor.uppercase()}. $titulo. $editora, $anoPublicacao.")
        } else {
            println("${autor.uppercase()}. $titulo. $anoPublicacao.")
        }
    }
}

fun main(){
    var livro1 = Livro("A volta dos que não foram", "Felipe", 1915, "Panini")
    livro1.fichaBibliografica()
}
