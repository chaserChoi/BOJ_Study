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

	const MOD = 10
	const PERIOD = 60

	// 피사노 주기를 이용한 입력 크기 축소
	N = (N-1)%PERIOD + 1

	if N <= 2 {
		fmt.Fprintln(writer, N)
		return
	}

	prev2, prev1 := 1, 2

	for i := 3; i <= N; i++ {
		prev2, prev1 = prev1, (prev2+prev1)%MOD
	}

	fmt.Fprintln(writer, prev1)
}
