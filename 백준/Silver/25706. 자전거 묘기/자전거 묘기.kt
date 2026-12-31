import java.util.StringTokenizer

fun main() = with(System.`in`.bufferedReader()) {
    val n = readLine().toInt()
    val st = StringTokenizer(readLine())

    val h = IntArray(n + 1)
    val dp = IntArray(n + 1)

    // 점프대 높이 입력
    for (i in 1..n) {
        h[i] = st.nextToken().toInt()
    }

    // 오른쪽에서 왼쪽으로 dp 계산
    for (i in n downTo 1) {
        val next = i + h[i] + 1

        // 도로를 벗어나는 경우
        if (next > n) {
            dp[i] = 1
        } else { // 다음 착지 위치의 결과 재사용
            dp[i] = dp[next] + 1
        }
    }

    val sb = StringBuilder()

    for (i in 1..n) {
        sb.append(dp[i]).append(' ')
    }

    println(sb)
}