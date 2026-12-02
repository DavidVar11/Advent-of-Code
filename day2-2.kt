fun main() {
    val r = 'r'
    val o = 'o'
    val y = 'y'
    val g = 'g'
    val b = 'b'
    val v = 'v'
    val sortOrder = listOf('r', 'v', 'b', 'g', 'y', 'o')
    var currentWaypoint = r
    println("Input the program here")
    val programChars = readInput("day2").toString().toCharArray()
    // println(programChars)
    val sortedProgramCharsList = programChars.sortedBy { sortOrder.indexOf(it) }
    // println(sortedProgramCharsList)
    var steps = 0
    for (char in sortedProgramCharsList) {
        when (currentWaypoint) {
            r -> {
                when (char) {
                    r -> {
                        steps = steps + 6
                        currentWaypoint = r
                    }

                    o -> {
                        steps = steps + 1
                        currentWaypoint = o
                    }

                    y -> {
                        steps = steps + 2
                        currentWaypoint = y
                    }

                    g -> {
                        steps = steps + 3
                        currentWaypoint = g
                    }

                    b -> {
                        steps = steps + 4
                        currentWaypoint = b
                    }

                    v -> {
                        steps = steps + 5
                        currentWaypoint = v
                    }

                    else -> {}
                }
            }

            o -> {
                when (char) {
                    r -> {
                        steps = steps + 5
                        currentWaypoint = r
                    }

                    o -> {
                        steps = steps + 6
                        currentWaypoint = o
                    }

                    y -> {
                        steps = steps + 1
                        currentWaypoint = y
                    }

                    g -> {
                        steps = steps + 2
                        currentWaypoint = g
                    }

                    b -> {
                        steps = steps + 3
                        currentWaypoint = b
                    }

                    v -> {
                        steps = steps + 4
                        currentWaypoint = v
                    }

                    else -> {}
                }
            }

            y -> {
                when (char) {
                    r -> {
                        steps = steps + 4
                        currentWaypoint = r
                    }

                    o -> {
                        steps = steps + 5
                        currentWaypoint = o
                    }

                    y -> {
                        steps = steps + 6
                        currentWaypoint = y
                    }

                    g -> {
                        steps = steps + 1
                        currentWaypoint = g
                    }

                    b -> {
                        steps = steps + 2
                        currentWaypoint = b
                    }

                    v -> {
                        steps = steps + 3
                        currentWaypoint = v
                    }

                    else -> {}
                }
            }

            g -> {
                when (char) {
                    r -> {
                        steps = steps + 3
                        currentWaypoint = r
                    }

                    o -> {
                        steps = steps + 4
                        currentWaypoint = o
                    }

                    y -> {
                        steps = steps + 5
                        currentWaypoint = y
                    }

                    g -> {
                        steps = steps + 6
                        currentWaypoint = g
                    }

                    b -> {
                        steps = steps + 1
                        currentWaypoint = b
                    }

                    v -> {
                        steps = steps + 2
                        currentWaypoint = v
                    }

                    else -> {}
                }
            }

            b -> {
                when (char) {
                    r -> {
                        steps = steps + 2
                        currentWaypoint = r
                    }

                    o -> {
                        steps = steps + 3
                        currentWaypoint = o
                    }

                    y -> {
                        steps = steps + 4
                        currentWaypoint = y
                    }

                    g -> {
                        steps = steps + 5
                        currentWaypoint = g
                    }

                    b -> {
                        steps = steps + 6
                        currentWaypoint = b
                    }

                    v -> {
                        steps = steps + 1
                        currentWaypoint = v
                    }

                    else -> {}
                }
            }

            v -> {
                when (char) {
                    r -> {
                        steps = steps + 1
                        currentWaypoint = r
                    }

                    o -> {
                        steps = steps + 2
                        currentWaypoint = o
                    }

                    y -> {
                        steps = steps + 3
                        currentWaypoint = y
                    }

                    g -> {
                        steps = steps + 4
                        currentWaypoint = g
                    }

                    b -> {
                        steps = steps + 5
                        currentWaypoint = b
                    }

                    v -> {
                        steps = steps + 6
                        currentWaypoint = v
                    }

                    else -> {}
                }
            }
        }
    }
    println(steps)
}
