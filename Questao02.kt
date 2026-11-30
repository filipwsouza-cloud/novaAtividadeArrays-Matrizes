// Questão 2: Busca e Interrupção
fun main() {
    val transacoes = arrayOf("TX101", "TX202", "TX303", "TX404", "TX505")
    val codigoBuscado = "TX303"
    var encontrado = false

    for (i in transacoes.indices) {
        if (transacoes[i] == codigoBuscado) {
            println("Código $codigoBuscado encontrado na posição (índice): $i")
            encontrado = true
            break
        }
    }

    if (!encontrado) {
        println("Código $codigoBuscado não encontrado.")
    }
}
