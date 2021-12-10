package `sonar-sweep`

fun main() {
    val day1 = getFile("/day1.txt")
    val list = day1.split("\r\n").mapNotNull { it.toIntOrNull() }
    val mResult1 = Measurements(list).determine(1)
    println(mResult1)
    val mResult3 = Measurements(list).determine(3)
    println(mResult3)
}

fun getFile(path: String): String {
   return object {}.javaClass.getResource(path).readText()
}
