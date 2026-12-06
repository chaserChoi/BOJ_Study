import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine()); // 도시 개수
        long[] distance = new long[N - 1]; // 도로 길이
        StringTokenizer st = new StringTokenizer(br.readLine());

        for (int i = 0; i < N - 1; i++) {
            distance[i] = Long.parseLong(st.nextToken());
        }

        st = new StringTokenizer(br.readLine()); // 주유소 가격

        long minPrice = Long.MAX_VALUE;
        long totalCost = 0L;

        for (int i = 0; i < N; i++) {
            long curr = Long.parseLong(st.nextToken());

            // 마지막 도시는 목적지이므로 비용 계산 제외
            if (i == N - 1) {
                break;
            }

            // 지금까지 방문한 주유소 최소 가격 갱신
            minPrice = Math.min(minPrice, curr);

            totalCost += minPrice * distance[i];
        }

        System.out.println(totalCost);
    }
}