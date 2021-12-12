package bingo

class BingoTable(private val nums: Array<Array<BingoTableValue>>) {
    private val rows = 5
    private val cols = 5
    private var lastNum = -1
    private var acceptedNumbers = 0

    private var bingoRound = -1

    fun setValue(number: Int): Boolean {
        for (row in 0 until rows) {
            for (col in 0 until cols) {
                if (nums[row][col].isNumber(number)) {
                    nums[row][col].toSelected()
                }
            }
        }

        lastNum = number
        acceptedNumbers++
        val bingo = isBingo()

        if (bingo && bingoRound == -1) {
            bingoRound = acceptedNumbers
        }

        return bingo
    }

    fun value(): Int {
        var sum = 0
        for (row in 0 until rows) {
            for (col in 0 until cols) {
                if (!nums[row][col].isSelected()) {
                    sum += nums[row][col].value()
                }
            }
        }

        return sum * this.lastNum
    }

    fun bingoRound(): Int {
        return bingoRound
    }

    private fun isBingo(): Boolean {
        return checkRows() || checkCols()
    }

    private fun checkRows(): Boolean {
        for (row in 0 until rows) {
            if (allSelectedInRow(row)) {
                return true
            }
        }

        return false
    }

    private fun checkCols(): Boolean {
        for (col in 0 until cols) {
            if (allSelectedInCol(col)) {
                return true
            }
        }

        return false
    }

    private fun allSelectedInRow(index: Int): Boolean {
        var c = 0
        for (col in 0 until cols) {
            if (nums[index][col].isSelected()) {
                c++
            }
        }

        return c == cols
    }

    private fun allSelectedInCol(index: Int): Boolean {
        var c = 0
        for (row in 0 until rows) {
            if (nums[row][index].isSelected()) {
                c++
            }
        }

        return c == rows
    }
}