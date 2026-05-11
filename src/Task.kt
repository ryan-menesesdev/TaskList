import java.time.LocalDate

data class Task(
    val id: Int = generateId(),
    var title: String,
    var description: String,
    var isCompleted: Boolean,
    var createdAt: LocalDate = LocalDate.now()
) {
    companion object {
        private var nextId = 1

        private fun generateId(): Int {
            return nextId++
        }
    }

    override fun toString(): String {
        return """
            ID: $id,
            TÍTULO: $title
            DESCRIÇÃO: $description
            STATUS: ${if (isCompleted) "CONCLUÍDA" else "NÃO CONCLUÍDA"}
            CRIADO EM: $createdAt
            """
    }
}
