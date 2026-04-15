class TodoRepository {
    private val todos = mutableListOf<Todo>()
    private var nextId = 1

    fun add(title: String): Todo {
        val todo = Todo(nextId++, title)
        todos.add(todo)
        return todo
    }

    fun getAll(): List<Todo> = todos.toList()

    fun findById(id: Int): Todo? = todos.find { it.id == id }

    fun complete(id: Int): Boolean {
        val todo = findById(id) ?: return false
        if (todo.isDone) return false
        todo.isDone = true
        return true
    }

    fun delete(id: Int): Boolean {
        val todo = findById(id) ?: return false
        todos.remove(todo)
        return true
    }
}
