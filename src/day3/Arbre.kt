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

    data class Point(
        val y: Int,
        val x: Int,
        val hasTree: Boolean,
    )

    // x gap between first & second is count of rows to skip between 1 & 3, and 2 & 4
    // y gap between first and second is x gap between 1 & 3, and 2 & 4
    fun countRotatedSquares(grid: String): Int {
        val a = grid.split("\n").mapIndexed { y, string ->
            string.mapIndexed { x, ch ->
                Point(x = x, y = y, hasTree = ch == '#')
            }
        }
        val flattened = a.flatten()

        val squares = mutableSetOf<Set<Point>>()
        var startIndex = 0
        while (startIndex < flattened.size - 1) {
            val indexOfFirstTree = findNextTreeIndex(startIndex, flattened)
            if (indexOfFirstTree > -1) {
                startIndex = indexOfFirstTree + 1
                val x1 = flattened[indexOfFirstTree]

                var secondIndex = indexOfFirstTree + 1
                while(secondIndex < flattened.size - 1) {
                    val indexOfX2 = findNextTreeIndex(secondIndex, flattened)
                    if (indexOfX2 > -1) {
                        secondIndex = indexOfX2 + 1

                        val x2 = flattened[indexOfX2]
                        val gapX = x2.x - x1.x
                        val gapY = x2.y - x1.y

                        val x3 = Point(
                            y = x1.y + gapX,
                            x = x1.x - gapY,
                            hasTree = true,
                        )
                        val x4 = Point(
                            y = x2.y + gapX,
                            x = x2.x - gapY,
                            hasTree = true,
                        )

                        if (x3 in flattened && x4 in flattened) {
                            squares.add(setOf(x1, x2, x3, x4))
                        }
                    } else {
                        secondIndex = flattened.size - 1
                    }
                }
            } else {
                startIndex = flattened.size - 1
            }
        }

        return squares.size
    }

    fun findNextTreeIndex(start: Int, flattened: List<Point>): Int {
        val remaining = flattened.subList(start, flattened.size)
        return remaining.indexOfFirst { it.hasTree }.let {
            if (it == -1) -1 else it + start
        }
    }
}