import java.io.File
import java.util.Locale

// Questão 5 — Processador de Folha de Pagamento (CSV)
fun main() {
    val arquivo = File("funcionarios.txt")
    arquivo.writeText(
        "Ana;3500.0\n" +
        "Bruno;4800.0\n" +
        "Carla;2900.0\n" +
        "Diego;6200.0\n" +
        "Elena;3100.0"
    )

    if (arquivo.exists()) {
        val linhas = arquivo.readLines().filter { it.isNotBlank() }
        val nomes = mutableListOf<String>()
        val salarios = mutableListOf<Double>()

        for (linha in linhas) {
            val dados = linha.split(";")
            nomes.add(dados[0].trim())
            salarios.add(dados[1].trim().toDouble())
        }

        val mediaSalarial = salarios.sum() / salarios.size
        println("Média salarial da empresa: R$ ${String.format(Locale.US, "%.2f", mediaSalarial)}")
        println("Funcionários que ganham acima da média:")

        for (i in nomes.indices) {
            if (salarios[i] > mediaSalarial) {
                println(nomes[i])
            }
        }
    } else {
        println("Erro: Arquivo funcionarios.txt não encontrado!")
    }
}
