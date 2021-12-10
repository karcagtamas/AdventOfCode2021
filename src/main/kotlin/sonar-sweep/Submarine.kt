package `sonar-sweep`

class Submarine {
    var depth = 0;
    var horizontal = 0;
    var aim = 0;

    fun move(command: String, value: Int) {
        when (command) {
            "forward" -> {
                horizontal += value;
                depth += value * aim;
            }
            "up" -> {
                aim -= value;
            }
            "down" -> {
                aim += value;
            }
            else -> {
                throw Exception("Invalid command");
            }
        }
    }

    fun result(): Int {
        return depth * horizontal;
    }
}