import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());

        // 1은 소수가 아님
        if (N == 1) {
            System.out.println(0);
            return;
        }

        // 1. 에라토스테네스 체
        boolean[] isComposite = new boolean[N + 1];

        isComposite[0] = true;
        isComposite[1] = true;

        for (int i = 2; i * i <= N; i++) {
            // i = 소수
            if (!isComposite[i]) {
                // i의 배수를 합성수로
                for (int j = i * i; j <= N; j += i) {
                    isComposite[j] = true;
                }
            }
        }

        // 2. 소수 리스트
        List<Integer> primes = new ArrayList<>();

        for (int i = 2; i <= N; i++) {
            if (!isComposite[i]) {
                primes.add(i);
            }
        }

        // 3. 투 포인터
        int left = 0;
        int sum = 0;
        int count = 0;

        // 4. 연속된 소수의 합 탐색
        for (int right = 0; right < primes.size(); right++) {
            // 오른쪽 포인터가 가리키는 소수 추가
            sum += primes.get(right);

            // 현재 합이 N보다 크면 => 왼쪽 구간 축소
            while (sum > N) {
                sum -= primes.get(left);
                left++;
            }

            // 현재 합이 N과 같으면 경우의 수 증가
            if (sum == N) {
                count++;
            }
        }

        System.out.println(count);
    }

}