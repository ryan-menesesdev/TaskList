interface TaskManagerInterface {
    fun addTask(task: Task)
    fun getTasks(): List<Task>
    fun getTaskById(id: Int): Task?
    fun updateTask(id: Int)
    fun deleteTask(id: Int)
    fun getFilteredTasks(isCompleted: Boolean): List<Task>
}