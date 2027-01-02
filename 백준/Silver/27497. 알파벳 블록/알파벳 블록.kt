
fun main() {
    val br = System.`in`.bufferedReader()
    val n = br.readLine().toInt()

    val deque = ArrayDeque<Char>(n) // 실제 알파벳 블록 저장 덱

    // 블록이 추가된 방향을 저장하는 스택
    val stack = IntArray(n)
    var top = 0

    repeat(n) {
        val command = br.readLine()

        when (command[0]) {
            '1' -> {
                // 문자열 맨 뒤에 블록 추가
                deque.addLast(command[2])
                stack[top++] = 1
            }
            '2' -> {
                // 문자열 맨 앞에 블록 추가
                deque.addFirst(command[2])
                stack[top++] = 2
            }
            '3' -> {
                // 제거할 블록이 있는 경우
                if (top > 0) {
                    val direction = stack[--top]

                    if (direction == 1) {
                        deque.removeLast()
                    } else {
                        deque.removeFirst()
                    }
                }
            }
        }
    }

    if (deque.isEmpty()) {
        println(0)
    } else {
        val sb = StringBuilder(deque.size)

        for (c in deque) {
            sb.append(c)
        }

        println(sb)
    }
}