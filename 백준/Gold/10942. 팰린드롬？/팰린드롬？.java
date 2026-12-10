import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());

        int[] arr = new int[N + 1];
        boolean[][] dp = new boolean[N + 1][N + 1];

        StringTokenizer st = new StringTokenizer(br.readLine());

        // 수열
        for (int i = 1; i <= N; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }

        // 1. 구간의 길이 = 1인 경우
        for (int i = 1; i <= N; i++) {
            dp[i][i] = true;
        }

        // 2, 구간의 길이 = 2인 경우
        for (int i = 1; i < N; i++) {
            dp[i][i + 1] = (arr[i] == arr[i + 1]);
        }

        // 3. 구간의 길이 = 3인 경우
        for (int len = 3; len <= N; len++) {
            for (int start = 1; start + len - 1 <= N; start++) {
                int end = start + len - 1;

                // 양쪽 끝 원소가 같고, 내부 구간이 팰린드롬인 경우
                dp[start][end] = (arr[start] == arr[end]) && dp[start + 1][end - 1];
            }
        }

        // 질문의 개수
        int M = Integer.parseInt(br.readLine());

        StringBuilder sb = new StringBuilder(M * 2);

        // 질문 처리
        for (int i = 0; i < M; i++) {
            st = new StringTokenizer(br.readLine());

            int S = Integer.parseInt(st.nextToken());
            int E = Integer.parseInt(st.nextToken());

            // 미리 계산한 dp 배열 조회
            sb.append(dp[S][E] ? 1 : 0).append('\n');
        }

        System.out.println(sb);
    }
}