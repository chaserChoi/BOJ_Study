import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        // 두 문자열
        char[] A = br.readLine().toCharArray();
        char[] B = br.readLine().toCharArray();

        int N = A.length;
        int M = B.length;

        // dp[i][j]: A의 처음 i개 문자와 B의 처음 j개 문자의 LCS 길이
        int[][] dp = new int[N + 1][M + 1];

        // 1. dp를 이용한 lcs 길이 계산
        for (int i = 1; i <= N; i++) {
            for (int j = 1; j <= M; j++) {
                if (A[i - 1] == B[j - 1]) {
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }

        // 2. lcs 길이
        int length = dp[N][M];

        System.out.println(length);

        // lcs 길이 = 0 => 종료
        if (length == 0) {
            return;
        }

        // dp 배열 역추적
        StringBuilder lcs = new StringBuilder(length);

        int i = N;
        int j = M;

        while (i > 0 && j > 0) {
            if (A[i - 1] == B[j - 1]) {
                // 공통 문자 저장
                lcs.append(A[i - 1]);

                // 대각선 방향 이동
                i--;
                j--;
            } else if (dp[i - 1][j] >= dp[i][j - 1]) {
                i--; // 위쪽 방향 이동
            } else {
                j--; // 왼쪽 방향 이동
            }
        }

        // 역순으로 저장된 lcs 뒤집어 출력
        System.out.println(lcs.reverse());
    }

}