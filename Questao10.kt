// Questão 10: Boletim de Alunos (Matriz de Desempenho)
fun main() {
    val notas = Array(3) { DoubleArray(2) }
    notas[0] = doubleArrayOf(8.5, 7.5)
    notas[1] = doubleArrayOf(5.0, 6.5)
    notas[2] = doubleArrayOf(9.0, 8.0)

    var somaGeralTurma = 0.0
    var totalNotas = 0

    for (aluno in notas.indices) {
        var somaAluno = 0.0
        for (nota in notas[aluno]) {
            somaAluno += nota
            somaGeralTurma += nota
            totalNotas++
        }

        val mediaAluno = somaAluno / notas[aluno].size
        val status = if (mediaAluno >= 7.0) "Aprovado" else "Reprovado"

        println("Aluno ${aluno + 1} -> Média: %.2f | Situação: %s".format(mediaAluno, status))
    }

    val mediaGeral = somaGeralTurma / totalNotas
    println("-----------------------------------------")
    println("Média geral da turma: %.2f".format(mediaGeral))
}
