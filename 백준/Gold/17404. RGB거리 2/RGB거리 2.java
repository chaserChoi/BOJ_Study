import java.io.*;
import java.util.*;

public class Main {

    static final int INF = 1_000_000_000;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());

        int[][] cost = new int[N + 1][3];
        int[][] dp = new int[N + 1][3];

        // 각 집의 색상별 비용
        for (int i = 1; i <= N; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());

            for (int color = 0; color < 3; color++) {
                cost[i][color] = Integer.parseInt(st.nextToken());
            }
        }

        int answer = INF;

        // 첫 번째 집의 색상 고정 (0 = red, 1 = green, 2 = blue)
        for (int start = 0; start < 3; start++) {
            // 첫 번째 집 dp 초기화
            for (int color = 0; color < 3; color++) {
                if (color == start) {
                    dp[1][color] = cost[1][color];
                } else {
                    dp[1][color] = INF;
                }
            }

            // 두 번째 집부터 N번째 집까지 dp
            for (int i = 2; i <= N; i++) {
                // 현재 집을 빨강으로 칠하는 경우
                dp[i][0] = Math.min(dp[i - 1][1], dp[i - 1][2]) + cost[i][0];

                // 햔재 집을 초록으로 칠하는 경우
                dp[i][1] = Math.min(dp[i - 1][0], dp[i - 1][2]) + cost[i][1];

                // 현재 집을 파랑으로 칠하는 경우
                dp[i][2] = Math.min(dp[i - 1][0], dp[i - 1][1]) + cost[i][2];
            }

            // 마지막 집의 생상이 첫 번째 집과 다른 경우만 => 최솟값 갱신
            for (int end = 0; end < 3; end++) {
                if (start != end) {
                    answer = Math.min(answer, dp[N][end]);
                }
            }
        }

        System.out.println(answer);
    }
}