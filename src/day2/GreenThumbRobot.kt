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

    private fun pointDistance(start: Int, end: Int): Int =
        end - start + if (end > start) 0 else visitOrderLength
}