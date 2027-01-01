fun main() = with(System.`in`.bufferedReader()) {
    val n = readLine().toInt()
    var set = HashSet<String>()
    var answer = 0

    repeat(n) {
        val name = readLine()

        if (name == "ENTER") {
            set = HashSet()
        } else if (set.add(name)) {
            answer++;
        }
    }

    println(answer)
}