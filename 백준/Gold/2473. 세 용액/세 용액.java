import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());

        long[] liquids = new long[N]; // 용액의 특성값

        StringTokenizer st = new StringTokenizer(br.readLine());

        for (int i = 0; i < N; i++) {
            liquids[i] = Long.parseLong(st.nextToken());
        }

        // 용액의 특성값 오름차순 정렬
        Arrays.sort(liquids);

        long minAbs = Long.MAX_VALUE; // 현재까지 가장 작은 절댓값

        // 최적의 세 용액을 저장할 변수
        long a = 0L;
        long b = 0L;
        long c = 0L;

        // 첫 번째 용액 고정
        for (int i = 0; i < N - 2; i++) {
            // 나머지 두 용액 탐색할 포인터
            int left = i + 1;
            int right = N - 1;

            // 투포인터
            while (left < right) {
                // 세 용액 합
                long sum = liquids[i] + liquids[left] + liquids[right];
                long abs = Math.abs(sum);

                // 최적의 조합 갱신
                if (abs < minAbs) {
                    minAbs = abs;

                    a = liquids[i];
                    b = liquids[left];
                    c = liquids[right];
                }

                // 합에 다른 포인터 이동
                if (sum == 0) {
                    // 0보다 좋은 결과는 없으므로 즉시 종료
                    System.out.println(a + " " + b + " " + c);
                    return;
                } else if (sum < 0) {
                    // 합을 증가시켜야 하므로 왼쪽 포인터 이동
                    left++;
                } else {
                    // 합을 감소기켜야 하므로 오른쪽 포인터 이동
                    right--;
                }
            }
        }

        System.out.println(a + " " + b + " " + c);
    }

}