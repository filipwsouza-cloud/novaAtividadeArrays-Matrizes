import java.io.File

// Questão 3 — Contador de Linhas e Caracteres
fun main() {
    val arquivo = File("poema.txt")
    arquivo.writeText(
        "No meio do caminho tinha uma pedra\n" +
        "Tinha uma pedra no meio do caminho\n" +
        "Tinha uma pedra\n" +
        "No meio do caminho tinha uma pedra\n" +
        "Nunca me esquecerei desse acontecimento"
    )

    if (arquivo.exists()) {
        val linhas = arquivo.readLines()
        val totalLinhas = linhas.size
        val totalCaracteres = linhas.sumOf { it.length }

        println("Total de linhas: $totalLinhas")
        println("Total de caracteres somados (sem quebras de linha): $totalCaracteres")
    } else {
        println("Erro: Arquivo poema.txt não encontrado!")
    }
}
