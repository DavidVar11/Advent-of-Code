fun main() {
    val list = readInput("day1").map { it.toInt() }
    println(list)
    val map: MutableMap<Int, Int> = mutableMapOf()
    var mostCommon1: Map<Int, Int> = mapOf(0 to 0)
    var mostCommon2: Map<Int, Int> = mapOf(0 to 0)
    var mostCommon3: Map<Int, Int> = mapOf(0 to 0)

    fun getMostCommon(number: Int) {
        if (number in map) {
            map[number] = map[number]!! + 1
        } else {
            map[number] = 1
        }
        if (map[number]!! > mostCommon1.values.elementAt(0)) {
            if (mostCommon1.keys.elementAt(0) == number) {
                mostCommon1 = mapOf(number to map[number]!!)
            } else if (mostCommon2.keys.elementAt(0) == number) {
                mostCommon2 = mostCommon1
                mostCommon1 = mapOf(number to map[number]!!)
            } else {
                mostCommon3 = mostCommon2
                mostCommon2 = mostCommon1
                mostCommon1 = mapOf(number to map[number]!!)
            }
        } else if (map[number]!! > mostCommon2.values.elementAt(0) &&
            !mostCommon1.containsKey(number)
        ) {
            if (mostCommon2.keys.elementAt(0) == number) {
                mostCommon2 = mapOf(number to map[number]!!)
            } else {
                mostCommon3 = mostCommon2
                mostCommon2 = mapOf(number to map[number]!!)
            }
        } else if (map[number]!! >
            mostCommon3.values.elementAt(
                0,
            ) && !mostCommon2.containsKey(number) && !mostCommon1.containsKey(number)
        ) {
            mostCommon3 = mapOf(number to map[number]!!)
        }
    }

    for (number in list) {
        println(number)
        getMostCommon(number)
    }

    println(map)
    println("1: $mostCommon1, 2: $mostCommon2, 3: $mostCommon3")
    println(mostCommon1.keys.elementAt(0) * mostCommon2.keys.elementAt(0) * mostCommon3.keys.elementAt(0))
}
