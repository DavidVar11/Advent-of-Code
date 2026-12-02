fun main() {
    val list = readInput("day1").map { it.toInt() }
    // println(list)
    val map: MutableMap<Int, Int> = mutableMapOf()

    fun getleastCommon(number: Int) {
        if (number in map) {
            map[number] = map[number]!! + 1
        } else {
            map[number] = 1
        }
    }

    for (number in list) {
        // println(number)
        getleastCommon(number)
    }

    // println(map)
    val sortedMap = map.toSortedMap(compareBy<Int> { map[it] }.thenBy { it })

    // println(sortedMap)
    println(sortedMap.keys.elementAt(0) * sortedMap.keys.elementAt(1) * sortedMap.keys.elementAt(2))
}
