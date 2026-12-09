import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());

        int[] arr = new int[N];

        StringTokenizer st = new StringTokenizer(br.readLine());

        // 용액 특성값
        for (int i = 0; i < N; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }

        // 투 포인터
        int left = 0;
        int right = N - 1;

        // 합의 최소 절댓값
        int min = Integer.MAX_VALUE;

        // 정답 저장
        int answer1 = 0;
        int answer2 = 0;

        while (left < right) {
            // 두 용액 특성값 합
            int sum = arr[left] + arr[right];

            // 최솟값 및 정답
            if (Math.abs(sum) < min) {
                min = Math.abs(sum);

                answer1 = arr[left];
                answer2 = arr[right];
            }

            // 합에 따라 포인터 이동
            if (sum < 0) {
                left++;
            } else if (sum > 0) {
                right--;
            } else {
                break;
            }
        }

        System.out.println(answer1 + " " + answer2);
    }

}