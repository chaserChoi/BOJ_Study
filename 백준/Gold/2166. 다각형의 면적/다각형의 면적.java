import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());

        long[] x = new long[N];
        long[] y = new long[N];

        // 꼭짓점 좌표
        for (int i = 0; i < N; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());

            x[i] = Long.parseLong(st.nextToken());
            y[i] = Long.parseLong(st.nextToken());
        }

        long sum = 0L;

        // 신발끈 공식
        for (int i = 0; i < N; i++) {
            int next = (i + 1) % N;

            sum += x[i] * y[next] - x[next] * y[i];
        }

        // 절댓값을 취한 후 2로 나누기
        double area = Math.abs(sum) / 2.0;

        // 소수점 첫째 자리까지 출력
        System.out.printf(Locale.US, "%.1f%n", area);
    }

}