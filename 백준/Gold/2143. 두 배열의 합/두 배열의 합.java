import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st;

        int T = Integer.parseInt(br.readLine());
        int n = Integer.parseInt(br.readLine());
        int[] A = new int[n];

        st = new StringTokenizer(br.readLine());

        for (int i = 0; i < n; i++) {
            A[i] = Integer.parseInt(st.nextToken());
        }

        int m = Integer.parseInt(br.readLine());
        int[] B = new int[m];

        st = new StringTokenizer(br.readLine());

        for (int i = 0; i < m; i++) {
            B[i] = Integer.parseInt(st.nextToken());
        }

        // 모든 부 배열 합 계산
        int[] sumA = getSubarraySums(A);
        int[] sumB = getSubarraySums(B);

        // 오름차순 정렬
        Arrays.sort(sumA);
        Arrays.sort(sumB);

        // 투 포인터
        int left = 0;
        int right = sumB.length - 1;

        long answer = 0L;

        // 투 포인터 탐색
        while (left < sumA.length && right >= 0) {
            long sum = (long) sumA[left] + sumB[right];

            if (sum < T) {
                // 현재 합이 목표값보다 작은 경우
                left++;
            } else if (sum > T) {
                // 현재 합이 목표값보다 큰 경우
                right--;
            } else {
                // 현재 합 == 목표값
                int valueA = sumA[left];
                int valueB = sumB[right];

                long countA = 0L;
                long countB = 0L;

                // 배열 A의 중복 원소 개수
                while (left < sumA.length && sumA[left] == valueA) {
                    countA++;
                    left++;
                }

                // 배열 B의 중복 원소 개수
                while (right >= 0 && sumB[right] == valueB) {
                    countB++;
                    right--;
                }

                // 가능한 모든 조합의 개수 누적
                answer += countA * countB;
            }
        }

        System.out.println(answer);
    }

    private static int[] getSubarraySums(int[] arr) {
        int n = arr.length;

        // 전체 부 배열 개수
        int size = n * (n + 1) / 2;

        int[] result = new int[size];

        int index = 0;

        for (int i = 0; i < n; i++) {
            int sum = 0;

            for (int j = i; j < n; j++) {
                sum += arr[j];
                result[index++] = sum;
            }
        }

        return result;
    }

}