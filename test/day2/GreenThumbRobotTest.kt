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

    @Test
    fun testLongestDistance() {
        assertEquals(32, robot.calculateLongestDistance("rybryb"))
        assertEquals(33, robot.calculateLongestDistance("vrvbvg"))
        assertEquals(55, robot.calculateLongestDistance("groovyyoyo"))
        assertEquals(103, robot.calculateLongestDistance("roygbvroygbvroygbv"))
    }
}