import java.util.StringTokenizer

fun main() = with(System.`in`.bufferedReader()) {
    val n = readLine().toInt()

    // 배열 기반 스택
    val scores = IntArray(n)
    val times = IntArray(n)

    var top = -1 // 스택 최상단 index
    var answer = 0 // 누적 과제 점수

    repeat(n) {
        val st = StringTokenizer(readLine())

        // 새로운 과제가 주어진 경우
        if (st.nextToken().toInt() == 1) {
            val a = st.nextToken().toInt()
            val t = st.nextToken().toInt()

            // push
            top++
            scores[top] = a
            times[top] = t
        }

        // 진행할 과제가 존재하는 경우
        if (top >= 0) {
            // 최상단 과제 1분 진행
            times[top]--

            // 과제를 완료한 경우
            if (times[top] == 0) {
                answer += scores[top]

                // pop
                top--
            }
        }
    }

    println(answer)
}