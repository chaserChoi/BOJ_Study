fun main() = with(System.`in`.bufferedReader()) {
    val n = readLine().toInt()
    val s = readLine()

    val INF = n + 1

    // dp[i]: 앞의 i개 문자를 구성하는 최소 병사 수
    val dp = IntArray(n + 1) { INF }

    // 빈 문자열을 구성하는 데 필요한 병사 수
    dp[0] = 0

    for (i in 0 until n) {
        // 도달할 수 없는 위치는 건너뜀
        if (dp[i] == INF) continue

        // 0으로 시작하는 숫자 -> 허용 X
        if (s[i] == '0') continue

        var num = 0

        // 최대 3자리 숫자까지 확인
        for (k in 1..3) {
            // 문자열 범위를 벗어나는 경우
            if (i + k > n) break

            // 다음 자릿수를 추가하여 숫자 생성
            num = num * 10 + (s[i + k - 1] - '0')

            // 최대 복무 일수를 초과하는 경우
            if (num > 641) break

            // 최소 병사 수 갱신
            dp[i + k] = minOf(
                dp[i + k],
                dp[i] + 1
            )
        }
    }

    println(dp[n])
}