package day2

import kotlin.test.Test
import kotlin.test.assertEquals

class GreenThumbRobotTest {
    val robot = GreenThumbRobot()

    @Test
    fun testDistanceCalculation() {
        assertEquals(16, robot.calculateDistance("obbvb"))
        assertEquals(11, robot.calculateDistance("roygbv"))
        assertEquals(30, robot.calculateDistance("vbgyor"))
        assertEquals(35, robot.calculateDistance("vvvvvv"))
    }
}