package `sonar-sweep`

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
}

fun getFile(path: String): String {
   return object {}.javaClass.getResource(path).readText()
}
