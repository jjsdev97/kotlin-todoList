class TodoCommand(private val repo: TodoRepository) {

    fun add() {
        print("title: ")
        val title = readLine()?.trim()
        if (title.isNullOrEmpty()) {
            println("title cannot be empty.")
            return
        }
        val todo = repo.add(title)
        println("[${todo.id}] '${todo.title}' added.")
    }

    fun list() {
        val todos = repo.getAll()
        if (todos.isEmpty()) {
            println("no todos.")
            return
        }
        println("--- list ---")
        todos.forEach { todo ->
            val status = if (todo.isDone) "✓" else "○"
            println("${todo.id}. [$status] ${todo.title}")
        }
    }

    fun complete() {
        list()
        if (repo.getAll().isEmpty()) return
        print("id to complete: ")
        val id = readLine()?.trim()?.toIntOrNull()
        if (id == null) {
            println("invalid id.")
            return
        }
        when {
            repo.findById(id)?.isDone == true -> println("already done.")
            repo.complete(id) -> println("marked as done!")
            else -> println("not found.")
        }
    }

    fun delete() {
        list()
        if (repo.getAll().isEmpty()) return
        print("id to delete: ")
        val id = readLine()?.trim()?.toIntOrNull()
        if (id == null) {
            println("invalid id.")
            return
        }
        val title = repo.findById(id)?.title
        if (repo.delete(id)) {
            println("'$title' deleted.")
        } else {
            println("not found.")
        }
    }
}
