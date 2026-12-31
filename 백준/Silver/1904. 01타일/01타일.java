import java.io.*;
import java.util.*;

public class Main {

    private static final int MOD = 15746;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());

        // 초기값 및 예외 처리
        if (N <= 2) {
            System.out.println(N);
            return;
        }

        int prev2 = 1; // dp[1]
        int prev1 = 2; // dp[2]

        // bottom-up dp (공간 최적화)
        for (int i = 3; i <= N; i++) {
            int curr = (prev1 + prev2) % MOD;

            // 다음 계산을 위한 값 갱신
            prev2 = prev1;
            prev1 = curr;
        }

        System.out.println(prev1);
    }

}