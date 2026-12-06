fun main() {
    val input = readInput2("day3")
    val treeMap = """$input""".toCharArray()
    var squares = 0
    // println(treeMap)
    for ((index, char) in treeMap.withIndex()) {
        if (char == '#') {
            val lineIndex = ((index) % 142)
            val line = (index - lineIndex) / 142
            // println(line)
            var otherLineIndex = index + 1
            while (otherLineIndex % 142 != 0) {
                if (treeMap.getOrNull(otherLineIndex) == '#') {
                    var differentLineIndex = index + (otherLineIndex - index) * 142
                    if (treeMap.getOrNull(differentLineIndex) == '#') {
                        var differentOtherLineIndex = differentLineIndex + (otherLineIndex - index)
                        if (treeMap.getOrNull(differentOtherLineIndex) == '#') {
                            squares++
                            otherLineIndex++
                        } else {
                            otherLineIndex++
                        }
                    } else {
                        otherLineIndex++
                    }
                } else {
                    otherLineIndex++
                }
            }
        }
    }
    // println(treeMap.size)
    println(squares)
}
