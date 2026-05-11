object TaskManager: TaskManagerInterface {

    private val availableTasks: MutableList<Task> = mutableListOf()

    override fun addTask(task: Task) {
        availableTasks.add(task)
        println(Result.Success("Task adicionada com sucesso. ID: ${task.id}"))
    }

    override fun getTasks(): List<Task> {
        return availableTasks
    }

    override fun getTaskById(id: Int): Task? {
        var taskFound: Task? = null
        availableTasks.forEach { task -> if (task.id == id) taskFound = task }
        return taskFound
    }

    override fun updateTask(id: Int) {
        var taskFound: Task? = null
        availableTasks.forEach { task -> if (task.id == id) taskFound = task }

        taskFound?.let {
            taskFound.isCompleted = !taskFound.isCompleted
            println(Result.Success("O status da Task foi alterado com sucesso. ID: $id"))
            return
        }

        println(Result.Error("Não foi possível alterar o status"))
    }

    override fun deleteTask(id: Int) {
        var taskFound: Task? = null
        availableTasks.forEach { task -> if (task.id == id) taskFound = task }

        taskFound?.let {
            availableTasks.remove(taskFound)
            println(Result.Success("A Task foi removida com sucesso. ID: $id"))
            return
        }

        println(Result.Error("Não foi possível remover a Task"))
    }

    override fun getFilteredTasks(isCompleted: Boolean): List<Task> {
        return availableTasks.filter { t -> t.isCompleted == isCompleted }
    }
}