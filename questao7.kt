import java.io.File

// Questão 7 — Mesclagem de Arquivos
fun main() {
    val arquivoTurmaA = File("turma_a.txt")
    arquivoTurmaA.writeText(
        "Lucas\n" +
        "Beatriz\n" +
        "Gabriel\n" +
        "Mariana"
    )

    val arquivoTurmaB = File("turma_b.txt")
    arquivoTurmaB.writeText(
        "Amanda\n" +
        "Felipe\n" +
        "Rafael\n" +
        "Camila"
    )

    if (arquivoTurmaA.exists() && arquivoTurmaB.exists()) {
        val alunosA = arquivoTurmaA.readLines().filter { it.isNotBlank() }
        val alunosB = arquivoTurmaB.readLines().filter { it.isNotBlank() }

        val listaGeralOrdenada = (alunosA + alunosB).sorted()

        val arquivoListaGeral = File("lista_geral.txt")
        arquivoListaGeral.writeText(listaGeralOrdenada.joinToString("\n"))

        println("Lista geral ordenada gravada em lista_geral.txt:")
        println(arquivoListaGeral.readText())
    } else {
        println("Erro: Um ou mais arquivos de turma não foram encontrados!")
    }
}
