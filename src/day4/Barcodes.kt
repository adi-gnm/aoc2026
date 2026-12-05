package day4

class Barcodes(val allowedLetters: Set<Char> = setOf('r', 'o', 'y', 'g', 'b', 'v')) {

    fun findTotalInstructions(barcodes: List<String>): Int =
        barcodes.sumOf { findShortestInstruction(it) }

    fun findTotalInstructionsP2(barcodes: List<String>): Int =
        findShortestInstruction(barcodes.joinToString(""))

    fun findShortestInstruction(barcode: String): Int {
        // min length = number of distinct letters
        val minLength = barcode.filter { it != '?' && it !in allowedLetters }
            .split("")
            .distinct()
            .size

        // start with first non-? letter
        val firstIndex = barcode.indexOfFirst { it != '?' }
        if (firstIndex == -1) {
            return 1
        }

        var patternLength = minLength
        do {
            val patternEndIndex = firstIndex + patternLength
            val pattern = barcode.substring(firstIndex, patternEndIndex)
            val remainingBarcode = barcode.substring(patternEndIndex)
            if (doesRepeatSuccessfully(pattern, remainingBarcode)) {
                return pattern.length
            }
            patternLength++
        } while (patternEndIndex <= barcode.length - 1)
        return -1
    }

    private fun doesRepeatSuccessfully(pattern: String, remainingBarcode: String): Boolean {
        // while iterating, check: if current length was repeated, will same letters fall at same index downstring. Ignore ? from check
        val indexedPattern = pattern.withIndex()
            .associate { (index, value) -> index to value }
            .toMutableMap()
        return remainingBarcode.foldIndexed(true) { index, acc, ch ->
            val equivalentIndexInPattern = index % pattern.length
            val isUnknownInPattern = indexedPattern[equivalentIndexInPattern] == '?'
            if (isUnknownInPattern) {
                indexedPattern[equivalentIndexInPattern] = ch
            }
            acc && (ch == '?' || isUnknownInPattern || ch == indexedPattern[equivalentIndexInPattern])
        }
    }
}