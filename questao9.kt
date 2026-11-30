import java.io.File

// Questão 9 — Auditoria de Estoque Crítico
fun main() {
    val arquivoEstoque = File("estoque_galpao.txt")
    arquivoEstoque.writeText(
        "15,-1,20,8\n" +
        "12,5,0,18\n" +
        "-1,9,14,3"
    )

    if (!arquivoEstoque.exists()) {
        println("Erro: Arquivo estoque_galpao.txt não encontrado!")
        return
    }

    val linhasArquivo = arquivoEstoque.readLines().filter { it.isNotBlank() }
    val matrizEstoque = Array(3) { IntArray(4) }

    for (i in 0 until 3) {
        val colunasTexto = linhasArquivo[i].split(",")
        for (j in 0 until 4) {
            matrizEstoque[i][j] = colunasTexto[j].trim().toInt()
        }
    }

    println("Iniciando auditoria do galpão...")
    var rupturaEncontrada = false

    for (i in matrizEstoque.indices) {
        for (j in matrizEstoque[i].indices) {
            val quantidade = matrizEstoque[i][j]

            // Corredor bloqueado (-1): pula para a próxima coluna
            if (quantidade == -1) {
                continue
            }

            // Ruptura de estoque (0): emite alerta e interrompe a auditoria inteira
            if (quantidade == 0) {
                println("ALERTA CRÍTICO: Ruptura de estoque na linha $i, coluna $j!")
                rupturaEncontrada = true
                break
            }

            println("Setor [$i][$j] verificado -> Quantidade: $quantidade caixas")
        }

        if (rupturaEncontrada) {
            break
        }
    }
}
