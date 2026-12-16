import java.io.*;
import java.util.*;

public class Main {

    private static final int INF = 1_000_000_000;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StreamTokenizer st = new StreamTokenizer(br);

        // dp[l][r]: 왼발 l, 오른발 r에서의 최소 힘
        int[][] dp = new int[5][5];
        int[][] next = new int[5][5];

        // dp
        for (int i = 0; i < 5; i++) {
            Arrays.fill(dp[i], INF);
        }

        // 처음에는 양발 모두 중앙에 위치
        dp[0][0] = 0;

        // 명령어 하나씩 처리
        while (st.nextToken() != StreamTokenizer.TT_EOF) {
            int x = (int) st.nval;

            if (x == 0) {
                break;
            }

            // 다음 dp 배열 초기화
            for (int i = 0; i < 5; i++) {
                Arrays.fill(next[i], INF);
            }

            // 가능한 모든 발 위치 탐색
            for (int l = 0; l < 5; l++) {
                for (int r = 0; r < 5; r++) {
                    // 도달할 수 없는 상태 제외
                    if (dp[l][r] == INF) {
                        continue;
                    }

                    // 1. 왼발 -> x로 이동
                    if (x != r) {
                        next[x][r] = Math.min(next[x][r], dp[l][r] + moveCost(l, x));
                    }

                    // 2. 오른발 -> x로 이동
                    if (x != l) {
                        next[l][x] = Math.min(next[l][x], dp[l][r] + moveCost(r, x));
                    }
                }
            }

            // dp 배열 교체
            int[][] temp = dp;
            dp = next;
            next = temp;
        }

        // 쵲종 최소 힘 계산
        int answer = INF;

        for (int l = 0; l < 5; l++) {
            for (int r = 0; r < 5; r++) {
                answer = Math.min(answer, dp[l][r]);
            }
        }

        System.out.println(answer);
    }

    // 발의 이동 비용 계산
    private static int moveCost(int from, int to) {
        if (from == to) {
            return 1;
        }
        if (from == 0) {
            return 2;
        }
        if (Math.abs(from - to) == 2) {
            return 4;
        }
        return 3;
    }

}