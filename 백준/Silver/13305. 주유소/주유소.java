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

        st = new StringTokenizer(br.readLine());

        long minPrice = Long.MAX_VALUE;
        int totalCost = 0;

        // 주유소 가격을 입력받으면서 비용 계산
        for (int i = 0; i < N - 1; i++) {
            long price = Long.parseLong(st.nextToken());

            // 최소 가격 갱신
            minPrice = Math.min(minPrice, price);

            // 이동 비용 누적
            totalCost += minPrice * distance[i];
        }

        System.out.println(totalCost);
    }
}