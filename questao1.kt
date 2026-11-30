import java.io.File

// Questão 1 — Diário Digital Simples
fun main() {
    print("Digite uma frase sobre o seu dia: ")
    val frase = readln()

    val arquivo = File("diario.txt")
    arquivo.writeText(frase)")

    if (arquivo.exists()) {
        val conteudo = arquivo.readText()
        println("\nConteúdo gravado em diario.txt:")
        println(conteudo)
    } else {
        println("Erro: Arquivo diario.txt não encontrado!")
    }
}
