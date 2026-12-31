package main

import (
	"bufio"
	"fmt"
	"os"
)

func main() {
	reader := bufio.NewReader(os.Stdin)
	writer := bufio.NewWriter(os.Stdout)
	defer writer.Flush()

	var N int
	fmt.Fscan(reader, &N)

	// 초기값 처리
	if N <= 2 {
		fmt.Fprintln(writer, 1)
		return
	}

	// int64 자료형을 사용 => 오버플로우 방지
	var prev2 int64 = 1 // dp[1]
	var prev1 int64 = 1 // dp[2]

	// bottom-up dp (공간 최적화)
	for i := 3; i <= N; i++ {
		prev2, prev1 = prev1, prev2+prev1
	}

	fmt.Fprintln(writer, prev1)
}
