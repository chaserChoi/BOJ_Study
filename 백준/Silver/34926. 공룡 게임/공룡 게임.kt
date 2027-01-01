fun main() = with(System.`in`.bufferedReader()) {
    val (n, k) = readLine().split(" ").map { it.toInt() }
    val map = readLine()

    val dp = BooleanArray(n)
    dp[0] = true

    for (i in 1 until n) {
        if (map[i] == '_') {
            dp[i] = dp[i - 1] || (i >= k && dp[i - k])
        }
    }

    println(if (dp[n - 1]) "YES" else "NO")
}