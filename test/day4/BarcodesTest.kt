package day4

import kotlin.test.Test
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
}