import java.util.StringTokenizer

fun main() = with(System.`in`.bufferedReader()) {
    val n = readLine().toInt()

    // 전구 밝기 배열
    var st = StringTokenizer(readLine())
    val a = IntArray(n) { st.nextToken().toInt() }

    // 전구 초기 상태 입력
    st = StringTokenizer(readLine())

    var sum = 0
    var curr = 0
    var maxGain = Int.MIN_VALUE

    for (i in 0 until n) {
        val b = st.nextToken().toInt()

        // 초기 밝기 합 & 상태 뒤집었을 때의 변화량
        val gain = if (b == 1) {
            sum += a[i]
            -a[i]
        } else {
            a[i]
        }

        // 카데인 알고리즘
        curr = maxOf(gain, curr + gain)
        maxGain = maxOf(maxGain, curr)
    }

    // 초기 밝기 합 + 최대 변화량
    println(sum + maxGain)
}