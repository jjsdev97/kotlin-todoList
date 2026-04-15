fun main() {
    val repo = TodoRepository()
    val cmd = TodoCommand(repo)

    println("=== Todo Application ===")
    println("commands: add, list, done, delete, quit")

    while (true) {
        print("\n> ")
        when (readLine()?.trim()) {
            "add" -> cmd.add()
            "list" -> cmd.list()
            "done" -> cmd.complete()
            "delete" -> cmd.delete()
            "quit" -> {
                println("end.")
                return
            }
            else -> println("unknown command. (add, list, done, delete, quit)")
        }
    }
}
