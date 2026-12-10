import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int S = Integer.parseInt(st.nextToken());

        int[] arr = new int[N];

        st = new StringTokenizer(br.readLine()); // 수열

        for (int i = 0; i < N; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }

        int left = 0;
        int sum = 0;
        int minLength = N + 1;

        // 투 포인터
        for (int right = 0; right < N; right++) {
            // 오른쪽 원소를 추가하여 구간 확장
            sum += arr[right];

            // 부분합이 S 이상 -> 구간 축소
            while (sum >= S) {
                // 최소 구간 길이 갱신
                minLength = Math.min(minLength, right - left + 1);

                // 왼쪽 원소를 제거하여 구간 축소
                sum -= arr[left];
                left++;
            }
        }

        // 조건 만족하는 구간이 없는 경우
        if (minLength == N + 1) {
            System.out.println(0);
        } else {
            System.out.println(minLength);
        }
    }
}