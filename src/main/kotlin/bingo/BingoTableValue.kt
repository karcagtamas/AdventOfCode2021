package bingo

class BingoTableValue(private val number: Int) {
    private var selected = false

    fun isNumber(num: Int): Boolean {
        return this.number == num;
    }

    fun value(): Int {
        return this.number
    }

    fun toSelected() {
        this.selected = true
    }

    fun isSelected(): Boolean {
        return this.selected
    }
}