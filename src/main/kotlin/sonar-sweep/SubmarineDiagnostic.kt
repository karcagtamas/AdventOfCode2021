package `sonar-sweep`

import kotlin.math.pow
import kotlin.math.roundToInt

class SubmarineDiagnostic(private val binaries: List<String>) {
    var gammaRate = 0
    var gammaRateBinary = "00000"
    var epsilonRate = 0
    var epsilonRateBinary = "00000"

    var oxygenRatingBinary = ""
    var oxygenRating = 0
    var co2RatingBinary = ""
    var co2Rating = 0

    fun calculateConsumption () {
        val width: Int = binaries[0].length

        var gamma = ""

        for (col in 0 until width) {
            var countZero = 0
            for (row in binaries.indices) {
                if (binaries[row][col] == '0') {
                    countZero++
                }
            }

            gamma += if (countZero > (binaries.size - countZero)) {
                "0"
            } else {
                "1"
            }
        }

        gammaRateBinary = gamma
        gammaRate = fromBinary(gamma)

        var epsilon = ""

        for (element in gamma) {
            epsilon += if (element == '0') {
                "1"
            } else {
                "0"
            }
        }

        epsilonRateBinary = epsilon
        epsilonRate = fromBinary(epsilon)
    }

    fun calculateLifeSupport() {
        val width: Int = binaries[0].length
        var oxygenFilteredList = binaries
        var co2FilteredList = binaries

        for (col in 0 until width) {
            var oxygenCountZero = 0
            for (row in oxygenFilteredList.indices) {
                if (oxygenFilteredList[row][col] == '0') {
                    oxygenCountZero++
                }
            }

            var oxygenFilterValue = '1'
            if (oxygenCountZero > oxygenFilteredList.size - oxygenCountZero) {
                oxygenFilterValue = '0'
            }

            oxygenFilteredList = oxygenFilteredList.filter { it[col] == oxygenFilterValue }

            if (oxygenFilteredList.size == 1) {
                oxygenRatingBinary = oxygenFilteredList[0]
                oxygenRating = fromBinary(oxygenRatingBinary)
            }

            var co2CountZero = 0

            for (row in co2FilteredList.indices) {
                if (co2FilteredList[row][col] == '0') {
                    co2CountZero++
                }
            }

            var co2FilterValue = '0'
            if (co2CountZero > co2FilteredList.size - co2CountZero) {
                co2FilterValue = '1'
            }

            co2FilteredList = co2FilteredList.filter { it[col] == co2FilterValue }

            if (co2FilteredList.size == 1) {
                co2RatingBinary = co2FilteredList[0]
                co2Rating = fromBinary(co2RatingBinary)
            }
        }
    }

    fun resultConsumption(): Int {
        return gammaRate * epsilonRate;
    }

    fun resultLifeSupport(): Int {
        return oxygenRating * co2Rating;
    }

    private fun fromBinary(bin: String): Int {
        var value = 0
        for (index in bin.length - 1 downTo 0) {
            val digit = bin[index].toString().toIntOrNull()

            if (digit != null) {
                value += (2.0.pow((bin.length - 1 - index).toDouble())).roundToInt() * digit
            }
        }

        return value
    }
}