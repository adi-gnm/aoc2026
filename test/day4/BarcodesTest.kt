package day4

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue


class BarcodesTest {

    @Test
    fun part1() {
        val inputs = listOf(
            "rgbrgbrgbr" to 3, //rgv
            "?rv" to 2, // vr
            "o??v???y" to 5, // ovyvo
            "??bg?v??" to 4, // bvbg
            "??b?????" to 1, // b
            "???" to 1, // ?
        )

        val barcodes = Barcodes()
        val passed = inputs.mapIndexed { index, (input, expected) ->
            val actual = barcodes.findShortestInstruction(input)
            val correct = actual == expected
            println("==== ${if (correct) "PASSED" else "FAILED (expected: $expected, actual: $actual)" } ====")
            correct
        }.all { it }

        assertTrue(passed)
    }

    @Test
    fun part2() {
        val inputs = listOf(
            "rro??",
            "?g",
            "?g???",
            "??r?????",
            "??g?",
            "??",
            "yy?v?o",
            "???v",
            "b?g??",
            "?y??v?or",
            "????r?o",
            "??",
            "?????",
            "?r??v?r",
        )

        assertEquals(16, Barcodes().findTotalInstructionsP2(inputs))
    }
}