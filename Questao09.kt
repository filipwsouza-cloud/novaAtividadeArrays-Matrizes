// Questão 9: Identificação de Zeros com Continue
fun main() {
    val matriz = arrayOf(
        intArrayOf(5, 0, 3),
        intArrayOf(0, -2, 8),
        intArrayOf(4, 0, 1)
    )

    var somaPositivos = 0

    for (i in matriz.indices) {
        for (j in matriz[i].indices) {
            val valor = matriz[i][j]
            if (valor == 0) {
                continue
            }
            if (valor > 0) {
                somaPositivos += valor
            }
        }
    }

    println("Soma dos valores maiores que zero: $somaPositivos")
}
