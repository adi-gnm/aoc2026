package day3

import kotlin.collections.indexOfFirst

class Arbre {
    fun countSquares(grid: String): Int {
        val flattened = grid.replace(Regex("\\s+"), "")
            .map {
                if (it == '#') 1 else 0
            }
        val rowLength = grid.indexOf('\n').takeIf { it > 0 }
            ?: error("Grid has no rows.")
        val numberOfRows = grid.count { it == '\n' } + 1

        var count = 0
        flattened.forEachIndexed { start, _ ->
            if (flattened[start] != 1) {
                return@forEachIndexed
            }

            val positionInRow = start % rowLength
            val remainingInRow = rowLength - positionInRow - 1
            val currentRow = start / rowLength
            val remainingRows = numberOfRows - currentRow - 1
            var i = 0

            while (i < remainingInRow.coerceAtMost(remainingRows)) {
                i++
                val secondTree = start + i
                val isSecondATree = flattened[secondTree] == 1
                if (!isSecondATree) {
                    continue
                }

                // skip i rows
                val fourthTree = secondTree + i * rowLength

                val isFourthATree = flattened[fourthTree] == 1
                if (!isFourthATree) {
                    continue
                }

                val thirdTree = fourthTree - i
                val isThirdATree = flattened[thirdTree] == 1
                if (isThirdATree) {
                    count++
                }
            }
        }
        return count
    }
}