package day2

class GreenThumbRobot(visitOrder: String = "roygbv") {
    private val visitOrderIndexMap = visitOrder.mapIndexed { index, ch -> ch to index }.toMap()
    private val visitOrderLength = visitOrder.length
    private val start = visitOrder.first()

    fun calculateDistance(instructions: String): Int {
        return "$start$instructions"
            .mapNotNull { visitOrderIndexMap[it] }
            .zipWithNext()
            .sumOf { (start, end) ->
                pointDistance(start, end)
            }
    }

    fun calculateLongestDistance(instructions: String): Int {
        val instructionIndices = "$start$instructions"
            .mapNotNull { visitOrderIndexMap[it] }
            .toMutableList()

        var sum = 0

        var current = instructionIndices.removeFirstOrNull()
        while (current != null) {
            val next = if (instructionIndices.isEmpty()) {
                null
            } else {
                findFurthestPoint(current, instructionIndices).also {
                    sum += pointDistance(current, it)
                }
            }
            instructionIndices.remove(next)
            current = next
        }

        return sum
    }

    private fun findFurthestPoint(start: Int, options: List<Int>) = options.maxBy { pointDistance(start, it) }

    private fun pointDistance(start: Int, end: Int): Int =
        end - start + if (end > start) 0 else visitOrderLength
}