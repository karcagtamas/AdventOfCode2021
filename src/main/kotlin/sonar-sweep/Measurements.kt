package `sonar-sweep`

class Measurements(val list: List<Int>) {

    fun determine(windowSize: Int): Int {
        if (windowSize + 1 > list.size) {
            throw Exception("Invalid window size")
        }

        var c = 0

        for (index in windowSize until list.size) {
            if (getSum(index, windowSize) > getSum(index - 1, windowSize)) {
                c++
            }
        }

        return c
    }

    private fun getSum(lastIndex: Int, windowSize: Int): Int {
        var sum = 0

        for (index in lastIndex - windowSize + 1..lastIndex) {
            sum += list[index]
        }

        return sum
    }
}