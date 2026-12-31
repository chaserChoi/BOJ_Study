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

	// 사용 가능한 동전 종류
	coins := []int{1, 2, 5, 7}

	// dp[i]: i원을 지불하는 데 필요한 최소 동전 개수
	dp := make([]int, N+1)

	dp[0] = 0 // 초기값

	// Bottom-up dp
	for i := 1; i <= N; i++ {
		// 1원짜리 동전만 사용하는 경우
		dp[i] = i

		// 모든 종류의 동전 확인
		for _, coin := range coins {
			if i >= coin {
				candidate := dp[i-coin] + 1

				// 최소 동전 개수 갱신
				if candidate < dp[i] {
					dp[i] = candidate
				}
			}
		}
	}

	fmt.Fprintln(writer, dp[N])
}
