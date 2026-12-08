import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());

        int[] arr = new int[N]; // 각 장소의 꿀 양
        long[] prefix = new long[N + 1]; // 누적 합

        StringTokenizer st = new StringTokenizer(br.readLine());

        for (int i = 0; i < N; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
            prefix[i + 1] = prefix[i] + arr[i];
        }

        long total = prefix[N]; // 전체 꿀 양
        long max = 0L; // 최대 꿀 양

        // 가운데 벌 또는 벌통의 위치 탐색
        for (int i = 1; i < N - 1; i++) {
            // 1. 벌 - 벌 - 벌통
            long case1 = (total - arr[0] - arr[i]) + (total - prefix[i + 1]);

            // 2. 벌통 - 벌 - 벌
            long case2 = (total - arr[N - 1] - arr[i]) + prefix[i];

            // 3. 벌 - 벌통 - 벌
            long case3 = total - arr[0] - arr[N - 1] + arr[i];

            // 각 경우위 최댓값
            max = Math.max(max, case1);
            max = Math.max(max, case2);
            max = Math.max(max, case3);
        }

        System.out.println(max);
    }

}