import java.io.File

data class Jogador(val nome: String, val pontos: Int)

// Questão 10 — Sistema de Ranking de Jogo (Leitura, Ordenação e Atualização)
fun main() {
    val arquivoRanking = File("ranking.txt")

    // Cria o ranking inicial com 5 jogadores caso o arquivo ainda não exista
    if (!arquivoRanking.exists()) {
        arquivoRanking.writeText(
            "PlayerOne;9500\n" +
            "Shadow;8200\n" +
            "Valkyrie;7800\n" +
            "Pixel;6400\n" +
            "NoobMaster;5100"
        )
    }

    val jogadores = mutableListOf<Jogador>()
    arquivoRanking.readLines()
        .filter { it.isNotBlank() }
        .forEach { linha ->
            val dados = linha.split(";")
            val nome = dados[0].trim()
            val pontos = dados[1].trim().toInt()
            jogadores.add(Jogador(nome, pontos))
        }

    println("Ranking atual:")
    jogadores.forEachIndexed { indice, jogador ->
        println("${indice + 1}º ${jogador.nome} - ${jogador.pontos} pts")
    }

    print("\nDigite o nome do novo jogador: ")
    val novoNome = readln().trim()

    print("Digite a pontuação de $novoNome: ")
    val novaPontuacao = readln().trim().toIntOrNull()
    if (novaPontuacao == null) {
        println("Pontuação inválida! Operação cancelada.")
        return
    }

    jogadores.add(Jogador(novoNome, novaPontuacao))
    jogadores.sortByDescending { it.pontos }

    val top5 = jogadores.take(5)
    arquivoRanking.writeText(
        top5.joinToString("\n") { "${it.nome};${it.pontos}" }
    )

    println("\nTop 5 atualizado e salvo em ranking.txt:")
    top5.forEachIndexed { indice, jogador ->
        println("${indice + 1}º ${jogador.nome} - ${jogador.pontos} pts")
    }
}
