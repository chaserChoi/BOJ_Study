import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine()); // 도시 개수
        long[] distance = new long[N - 1]; // 도로 길이
        long[] price = new long[N]; // 주유소 가격

        // 도로 길이
        StringTokenizer st = new StringTokenizer(br.readLine());

        for (int i = 0; i < N - 1; i++) {
            distance[i] = Long.parseLong(st.nextToken());
        }

        // 각 도시 주유소 가격 입력
        st = new StringTokenizer(br.readLine());

        for (int i = 0; i < N; i++) {
            price[i] = Long.parseLong(st.nextToken());
        }

        long minPrice = price[0]; // 최소 가격
        int totalCost = 0; // 전체 비용

        // 그리디 알고리즘
        for (int i = 0; i < N - 1; i++) {
            // 현재까지 방문한 주유소 중 최소 가격 갱신
            minPrice = Math.min(minPrice, price[i]);

            // 다음 도시까지 이동하는 비용 누적
            totalCost += minPrice * distance[i];
        }

        System.out.println(totalCost);
    }
}