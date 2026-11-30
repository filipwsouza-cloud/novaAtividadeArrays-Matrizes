import java.io.File
import java.util.Locale

// Questão 8 — Boletim Escolar Persistente 
    val nomes = arrayOf("Ana", "Bruno", "Carla", "Diego")
    val notas = Array(4) { DoubleArray(3) }

    // Preenchendo as 3 notas de cada um dos 4 alunos
    notas[0] = doubleArrayOf(8.5, 7.0, 9.0)
    notas[1] = doubleArrayOf(5.0, 6.0, 5.5)
    notas[2] = doubleArrayOf(7.0, 7.5, 8.0)
    notas[3] = doubleArrayOf(4.5, 6.5, 5.0)

    val arquivoBoletim = File("boletim_final.txt")
    arquivoBoletim.writeText("")

    for (i in nomes.indices) {
        var soma = 0.0
        for (j in notas[i].indices) {
            soma += notas[i][j]
        }
        val media = soma / notas[i].size
        val mediaFormatada = String.format(Locale.US, "%.1f", media)
        val situacao = if (media >= 7.0) "Aprovado" else "Reprovado"

        arquivoBoletim.appendText("Aluno: ${nomes[i]} | Média: $mediaFormatada | Situação: $situacao\n")
    }

    println("Boletim gerado em boletim_final.txt:")
    println(arquivoBoletim.readText())
}
