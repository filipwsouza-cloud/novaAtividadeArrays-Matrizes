// Questão 5: Listagem com Índices
fun main() {
    val tarefas = arrayOf(
        "Revisar código Kotlin",
        "Fazer commit no GitHub",
        "Estudar matrizes",
        "Testar app no emulador"
    )

    for ((indice, tarefa) in tarefas.withIndex()) {
        println("${indice + 1}. $tarefa")
    }
}
