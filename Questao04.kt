// Questão 4: Filtragem de Pares com Step
fun main() {
    val numeros = IntArray(20) { it + 1 }
    var soma = 0

    for (i in 0 until numeros.size step 2) {
        println("Índice $i -> Valor: ${numeros[i]}")
        soma += numeros[i]
    }

    println("Soma dos valores nos índices pares: $soma")
}
