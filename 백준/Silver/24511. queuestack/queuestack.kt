import java.io.BufferedReader
import java.io.BufferedWriter
import java.io.InputStreamReader
import java.io.OutputStreamWriter
import java.util.StringTokenizer

fun main() {
    val br = BufferedReader(InputStreamReader(System.`in`))
    val bw = BufferedWriter(OutputStreamWriter(System.out))

    val n = br.readLine().trim().toInt()

    // 자료구조 종류 저장
    var st = StringTokenizer(br.readLine())
    val a = IntArray(n) { st.nextToken().toInt() }

    val deque = ArrayDeque<Int>()

    // 큐에 해당하는 원소만 덱에 저장
    st = StringTokenizer(br.readLine())

    repeat(n) { i ->
        val b = st.nextToken().toInt()

        if (a[i] == 0) {
            deque.addLast(b)
        }
    }

    val m = br.readLine().trim().toInt()
    st = StringTokenizer(br.readLine())

    // queuestack 연산 수행
    repeat(m) { i ->
        val c = st.nextToken().toInt()

        deque.addFirst(c)
        val result = deque.removeLast()

        if (i > 0) bw.write(" ")
        bw.write(result.toString())
    }

    bw.newLine()
    bw.flush()
}