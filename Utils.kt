import kotlin.io.path.Path
import kotlin.io.path.readText

fun readInput(name: String) = Path("$name.txt").readText().trim().lines()

fun readInput2(name: String) = Path("$name.txt").readText()
