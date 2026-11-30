// Questão 8: Análise de Diagonais
fun main() {
    val matriz = arrayOf(
        intArrayOf(10, 2, 3, 4),
        intArrayOf(5, 20, 7, 8),
        intArrayOf(9, 10, 30, 12),
        intArrayOf(13, 14, 15, 40)
    )

    var somaDiagonal = 0

    println("=== Matriz 4x4 ===")
    for (i in matriz.indices) {
        for (j in matriz[i].indices) {
            print("${matriz[i][j]}\t")
            if (i == j) {
                somaDiagonal += matriz[i][j]
            }
        }
        println()
    }

    println("\nSoma da Diagonal Principal: $somaDiagonal")
}
