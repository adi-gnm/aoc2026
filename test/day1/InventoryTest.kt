package day1

import kotlin.test.Test
import kotlin.test.assertEquals

class InventoryTest {
    val inventory = Inventory(
        listOf(
            57,
            57,
            55,
            57,
            76,
            78,
            57,
            45,
            43,
            78,
            43,
            76,
            43,
            78,
            57,
            45,
            57,
            76,
            43,
            43,
            76,
        )
    )

    @Test
    fun testCommonProductIds() {
        assertEquals(186276, inventory.commonProductIds())
    }

    @Test
    fun testUncommonProductIds() {
        assertEquals(193050, inventory.leastCommonProductIds())
    }
}