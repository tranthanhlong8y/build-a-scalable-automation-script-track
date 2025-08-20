Kotlin
import java.util.*

data class AutomationScript(val id: Int, val name: String, val description: String, val commands: List<String>)

class ScriptTracker {
    private val scripts: MutableMap<Int, AutomationScript> = mutableMapOf()

    fun addScript(script: AutomationScript) {
        scripts[script.id] = script
    }

    fun getScript(id: Int): AutomationScript? {
        return scripts[id]
    }

    fun getAllScripts(): List<AutomationScript> {
        return scripts.values.toList()
    }

    fun removeScript(id: Int) {
        scripts.remove(id)
    }
}

fun main() {
    val tracker = ScriptTracker()

    val script1 = AutomationScript(1, "Script 1", "This is script 1", listOf("command1", "command2"))
    val script2 = AutomationScript(2, "Script 2", "This is script 2", listOf("command3", "command4"))

    tracker.addScript(script1)
    tracker.addScript(script2)

    println("All Scripts:")
    tracker.getAllScripts().forEach { println(it) }

    println("\nGet Script by ID:")
    println(tracker.getScript(1))

    tracker.removeScript(1)

    println("\nAll Scripts after removal:")
    tracker.getAllScripts().forEach { println(it) }
}