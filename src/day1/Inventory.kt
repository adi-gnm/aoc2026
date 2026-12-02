package day1

class Inventory(val itemIds: List<Int>) {
    val inventoryMap = itemIds.groupingBy { it }.eachCount()

    val productIdsByFrequency = inventoryMap.entries
        .sortedByDescending { it.value }
        .map { it.key }

    fun commonProductIds() = productIdsByFrequency
        .take(3)
        .reduce { acc, i -> acc * i }

    fun leastCommonProductIds() = productIdsByFrequency
        .takeLast(3)
        .reduce { acc, i -> acc * i }
}