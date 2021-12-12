package bingo

class Bingo(private val nums: List<Int>) {
    private val tables: ArrayList<BingoTable> = arrayListOf()
    private var alreadyDetermined = false

    fun addTable(table: BingoTable) {
        tables.add(table)
    }

    fun determine(): Int {
        if (alreadyDetermined) {
            throw Exception("Already determined")
        }
        alreadyDetermined = true
        for (num in nums.indices) {
            val bingoTables = arrayListOf<Int>()
            for (index in 0 until tables.size) {
                if (tables[index].setValue(nums[num])) {
                    bingoTables.add(index)
                }
            }

            if (bingoTables.size == 1) {
                return tables[bingoTables[0]].value()
            } else if (bingoTables.size >= 2) {
                var maxValue = tables[bingoTables[0]].value()

                for (bingoIndex in 1 until bingoTables.size) {
                    val currValue = tables[bingoTables[bingoIndex]].value()
                    if (maxValue < currValue) {
                        maxValue = currValue
                    }
                }

                return maxValue
            }
        }

        return 0
    }

    fun determineLast(): Int {
        if (alreadyDetermined) {
            throw Exception("Already determined")
        }
        alreadyDetermined = true
        for (num in nums.indices) {
            for (index in 0 until tables.size) {
                if(tables[index].bingoRound() == -1) {
                    tables[index].setValue(nums[num])
                }
            }
        }

        var lastBingoRound = 0

        for (index in 0 until tables.size) {
            if (lastBingoRound < tables[index].bingoRound()) {
                lastBingoRound = tables[index].bingoRound()
            }
        }

        val bingoTables = tables.filter { it.bingoRound() == lastBingoRound }

        if (bingoTables.size == 1) {
            return bingoTables[0].value()
        }

        return 0
    }
}