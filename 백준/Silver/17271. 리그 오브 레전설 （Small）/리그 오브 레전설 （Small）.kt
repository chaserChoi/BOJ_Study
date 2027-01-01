import java.util.StringTokenizer

fun main() = with(System.`in`.bufferedReader()) {
    val (n, m) = readLine().split(" ").map { it.toInt() }
    val MOD = 1_000_000_007

    // dp[i]: i초를 채우는 스킬 조합 수
    val dp = IntArray(n + 1)
    dp[0] = 1 // 아무 스킬도 사용하지 않는 경우

    for (i in 1..n) {
        // 마지막에 A 스킬 사용하는 경우
        dp[i] = dp[i - 1]

        // 마지막에 B 스킬 사용하는 경우
        if (i >= m) {
            dp[i] = (dp[i] + dp[i - m]) % MOD
        }
    }

    println(dp[n])
}