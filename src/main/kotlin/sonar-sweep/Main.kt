package `sonar-sweep`

import bingo.Bingo
import bingo.BingoTable
import bingo.BingoTableValue

fun main() {
    // Day 1
    val day1 = getFile("/day1.txt")
    val list = day1.split("\r\n").mapNotNull { it.toIntOrNull() }
    val mResult1 = Measurements(list).determine(1)
    println(mResult1)
    val mResult3 = Measurements(list).determine(3)
    println(mResult3)

    // Day 2
    val day2 = getFile("/day2.txt")
    val sub = Submarine()

    day2.split("\r\n").forEach {
        val t = it.split(" ")

        if (t.size != 2) {
            return
        }

        val value = t[1].toIntOrNull() ?: return

        sub.move(t[0], value)
    }
    println(sub.depth)
    println(sub.horizontal)
    println(sub.result())

    // Day 3
    val subDiag = SubmarineDiagnostic(getFileRows("/day3.txt"))
    subDiag.calculateConsumption()
    subDiag.calculateLifeSupport()
    println(subDiag.resultConsumption())
    println(subDiag.resultLifeSupport())

    // Day 4
    val day4 = getFileRows("/day4.txt")
    val numberOrder = day4[0].split(",").mapNotNull { it.toIntOrNull() }
    val bingo = Bingo(numberOrder)

    var index = 2

    while (index < day4.size) {
        val rows = arrayListOf<Array<BingoTableValue>>()
        for (row in index until index+5) {
            val nums: Array<BingoTableValue> = day4[row].split(" ")
                .mapNotNull { it.toIntOrNull() }
                .map { BingoTableValue(it) }
                .toTypedArray()
            rows.add(nums)
        }

        val table = BingoTable(rows.toTypedArray())
        bingo.addTable(table)

        index += 6
    }

    // println(bingo.determine())
    println(bingo.determineLast())
}

fun getFile(path: String): String {
   return object {}.javaClass.getResource(path).readText()
}

fun getFileRows(path: String): List<String> {
    return getFile(path).split("\r\n")
}
