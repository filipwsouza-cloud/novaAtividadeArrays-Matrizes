import java.io.File

// Questão 2 — Registro Contínuo de Logs
fun main() {
    val eventos = arrayOf(
        "Sistema iniciado",
        "Usuário logado",
        "Backup concluído",
        "Sistema encerrado"
    )

    val arquivo = File("sistema.log")

    // Garante quebra de linha caso o arquivo já exista sem terminar com '\n'
    if (arquivo.exists() && arquivo.length() > 0 && !arquivo.readText().endsWith("\n")) {
        arquivo.appendText("\n")
    }

    for (evento in eventos) {
        arquivo.appendText("$evento\n")
    }

    println("Eventos adicionados com sucesso em ${arquivo.absolutePath}")
}
