package day3

import kotlin.test.Test
import kotlin.test.assertTrue

class ArbreTest {

    @Test
    fun countSquares() {
        val testGrids = listOf(
            """
                #...#
                .....
                .....
                .....
                #...#
            """.trimIndent() to 1,
            """
                .#..#
                .....
                .....
                .#..#
                .....
            """.trimIndent() to 1,
            """
                .#..#
                .....
                .....
                .#..#
                .....
            """.trimIndent() to 1,
            """
                .....
                .....
                .##..
                .##..
                .....

            """.trimIndent() to 1,
            """
                #.###
                .##.#
                ##.##
                .#.#.
                .##.#
            """.trimIndent() to 1,
            """
                #..#
                .##.
                .##.
                #..#
            """.trimIndent() to 2,
            """
                #...#
                .....
                ..#.#
                .....
                #.#.#
            """.trimIndent() to 2,
            """
                #...#..
                .......
                ..#...#
                .......
                #...#..
                .......
                ..#...#
            """.trimIndent() to 2,
            """
            .##..
            .##.#
            .....
            #.##.
            ..##.
            """.trimIndent() to 2,
            """
            #.#.#
            .....
            #.#.#
            .....
            #.#.#
            """.trimIndent() to 5,
            """
            #####
            #####
            #####
            #####
            #####
            """.trimIndent() to 30,
        )

        val arbre = Arbre()
        val passed = testGrids.mapIndexed { index, (grid, count) ->
            val actual = arbre.countRotatedSquares(grid)
            val success = count == actual
            println("==== $index: ${if (success) "PASSED" else "FAILED (expected: $count, actual: $actual)"} ====")
            if (!success) {
                println("==== grid $index: ====\n$grid\n\n")
            }
            success
        }
            .all { it }

        assertTrue(passed)
    }

    @Test
    fun countRotatedSquares() {
        val testGrids = listOf(
            """
                #...#
                .....
                .....
                .....
                #...#
            """.trimIndent() to 1,
            """
                .#...
                ....#
                .....
                #....
                ...#.
            """.trimIndent() to 1,
            """
                ..#..
                .....
                #...#
                .....
                ..#..
            """.trimIndent() to 1,
            """
                ....#..
                .......
                #......
                .......
                ......#
                .......
                ..#....
            """.trimIndent() to 1,
            """
                #..#..#
                .......
                .......
                #..#..#
                .......
                .......
                #..#..#
            """.trimIndent() to 6,
            """
                ..#....
                ....#..
                .#....#
                ...#...
                #....#.
                ..#....
                ....#..
            """.trimIndent() to 6,
            """
                #.###
                .##.#
                ##.##
                .#.#.
                .##.#
            """.trimIndent() to 5,
            """
                #######
                #######
                #######
                #######
                #######
                #######
                #######
            """.trimIndent() to 196,
        )

        val arbre = Arbre()

        val passed = testGrids.mapIndexed { index, (grid, count) ->
            val actual = arbre.countRotatedSquares(grid)
            val success = count == actual
            println("==== $index: ${if (success) "PASSED" else "FAILED (expected: $count, actual: $actual)"} ====")
            if (!success) {
                println("==== grid $index: ====\n$grid\n\n")
            }
            success
        }
            .all { it }

        assertTrue(passed)
    }
}