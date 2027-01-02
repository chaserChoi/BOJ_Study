import java.util.PriorityQueue
import java.util.StringTokenizer

fun main() {
    val br = System.`in`.bufferedReader()
    var st = StringTokenizer(br.readLine())

    val n = st.nextToken().toInt()
    val m = st.nextToken().toInt()

    val pq = PriorityQueue<Long>() // 최소 힙 생성

    st = StringTokenizer(br.readLine()) // 카드 입력 및 최소 힙에 삽입

    repeat(n) {
        pq.offer(st.nextToken().toLong())
    }

    // 카드 합체를 m번 반복
    repeat(m) {
        // 가장 작은 카드 두 장 제거
        val a = pq.poll()
        val b = pq.poll()

        val sum = a + b // 두 카드의 합 계산

        // 합한 값을 두 번 삽입
        pq.offer(sum)
        pq.offer(sum)
    }

    println(pq.sum())
}