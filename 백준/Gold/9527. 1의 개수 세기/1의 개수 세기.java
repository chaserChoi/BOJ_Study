import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        long A = Long.parseLong(st.nextToken());
        long B = Long.parseLong(st.nextToken());

        System.out.println(countOnes(B) - countOnes(A - 1));
    }

    private static long countOnes(long n) {
        long count = 0L;

        for (long bit = 1L; bit <= n; bit <<= 1L) {
            long cycle = bit << 1L;

            // 완전한 반복 주기에서 등장하는 1의 개수
            count += ((n + 1L) / cycle) * bit;

            // 나머지 구간에서 등장하는 1의 개수
            long remain = (n + 1L) % cycle;
            count += Math.max(0L, remain - bit);
        }

        return count;
    }
}