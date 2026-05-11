fun main() {
    TaskManager.addTask(Task(
        title = "Limpar quarto",
        description = "Descrição 1",
        isCompleted = false
    ))

    TaskManager.addTask(Task(
        title = "Limpar escritório",
        description = "Descrição 2",
        isCompleted = false
    ))

    TaskManager.addTask(Task(
        title = "Limpar banheiro",
        description = "Descrição 3",
        isCompleted = true
    ))

    TaskManager.updateTask(2)
    TaskManager.deleteTask(3)

    println("TODAS AS TASKS:")

    TaskManager.getTasks().forEach { task ->
        println(task)
    }

    println("TASKS CONCLUÍDAS:")

    TaskManager.getFilteredTasks(true).forEach { task ->
        println(task)
    }

    println("TASKS NÃO CONCLUÍDAS:")

    TaskManager.getFilteredTasks(false).forEach { task ->
        println(task)
    }
}