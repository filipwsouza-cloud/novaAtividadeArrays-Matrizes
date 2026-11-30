import java.io.File

// Questão 4 — Filtro de Números Pares
fun main() {
    val arquivoNumeros = File("numeros.txt")
    arquivoNumeros.writeText("")

    for (numero in 1..50) {
        arquivoNumeros.appendText("$numero\n")
    }

    val arquivoPares = File("pares.txt")
    arquivoPares.writeText("")

    if (arquivoNumeros.exists()) {
        arquivoNumeros.forEachLine { linha ->
            if (linha.isNotBlank()) {
                val numero = linha.trim().toInt()
                if (numero % 2 == 0) {
                    arquivoPares.appendText("$numero\n")
                }
            }
        }
        println("Arquivos numeros.txt e pares.txt gerados com sucesso!")
    } else {
        println("Erro: Arquivo numeros.txt não encontrado!")
    }
}
