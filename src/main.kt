import day4.Barcodes
import java.io.File

fun main() {
//    // day1
//    val inventory = Inventory(
//        readFile("src/day1/inventory.txt")
//            .mapNotNull { it.toIntOrNull() },
//    )
//    println(inventory.commonProductIds())
//    println(inventory.leastCommonProductIds())

//    // day 2
//    val instructions = readFile("src/day2/greenRobotInstructions.txt")
//        .joinToString("")
//    println(GreenThumbRobot().calculateDistance(instructions))
//    println(GreenThumbRobot().calculateLongestDistance(instructions))

//    // day 3
//    val forest = readFile("src/day3/forest.txt")
//        .joinToString("\n")
//    println(Arbre().countSquares(forest))
//    println(Arbre().countRotatedSquares(forest))

    // day 4
    val spoiledBarcodes = readFile("src/day4/spoiledBarcodes.txt")
    println(Barcodes().findTotalInstructions(spoiledBarcodes))
    println(Barcodes().findTotalInstructionsP2(spoiledBarcodes))
}

private fun readFile(path: String): List<String> = File(path)
    .bufferedReader()
    .use {
        it.readAllLines()
    }