import java.io.File

// Questão 6 — Validador de Senhas
fun main() {
    val arquivoSenhas = File("senhas.txt")
    arquivoSenhas.writeText(
        "12345\n" +
        "kotlin2026\n" +
        "abc\n" +
        "segura99\n" +
        "senha\n" +
        "mobileDev!"
    )

    val arquivoAprovadas = File("senhas_aprovadas.txt")
    arquivoAprovadas.writeText("")

    if (arquivoSenhas.exists()) {
        arquivoSenhas.forEachLine { senha ->
            // Nota Kotlin: dentro da lambda do forEachLine não é permitido usar 'continue' diretamente;
            // 'return@forEachLine' é o equivalente exato ao 'continue' para pular para a próxima linha.
            if (senha.length < 6) {
                return@forEachLine
            }
            arquivoAprovadas.appendText("$senha\n")
        }
        println("Senhas válidas gravadas em senhas_aprovadas.txt:")
        println(arquivoAprovadas.readText())
    } else {
        println("Erro: Arquivo senhas.txt não encontrado!")
    }
}
