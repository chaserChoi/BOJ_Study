import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());

        int[] r = new int[N + 1];
        int[] c = new int[N + 1];

        // 행렬의 크기 입력
        for (int i = 1; i <= N; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());

            r[i] = Integer.parseInt(st.nextToken());
            c[i] = Integer.parseInt(st.nextToken());
        }

        // dp[i][j]: i번째부터 j번째 행렬까지의 최소 곱셈 연산 횟수
        int[][] dp = new int[N + 1][N + 1];

        // dp[i][i]는 배열의 기본값인 0을 사용

        // 구간의 길이
        for (int len = 2; len <= N; len++) {
            // 구간의 시작 지점
            for (int i = 1; i <= N - len + 1; i++) {
                // 구간의 종료 지점
                int j = i + len - 1;

                dp[i][j] = Integer.MAX_VALUE;

                // 구간의 분할 지점
                for (int k = i; k < j; k++) {

                    int cost = dp[i][k] + dp[k + 1][j] + r[i] * c[k] * c[j];

                    dp[i][j] = Math.min(dp[i][j], cost);
                }
            }
        }

        System.out.println(dp[1][N]);
    }
}