import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in)
        );

        int n = Integer.parseInt(br.readLine());

        int[] A = new int[n];
        int[] B = new int[n];
        int[] C = new int[n];
        int[] D = new int[n];

        // 배열
        for (int i = 0; i < n; i++) {
            StringTokenizer st =
                    new StringTokenizer(br.readLine());

            A[i] = Integer.parseInt(st.nextToken());
            B[i] = Integer.parseInt(st.nextToken());
            C[i] = Integer.parseInt(st.nextToken());
            D[i] = Integer.parseInt(st.nextToken());
        }

        int size = n * n;

        int[] AB = new int[size];
        int[] CD = new int[size];

        // 두 배열씩 묶어서 모든 합 저장
        int idx = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                AB[idx] = A[i] + B[j];
                CD[idx] = C[i] + D[j];
                idx++;
            }
        }

        // 오름차순
        Arrays.sort(AB);
        Arrays.sort(CD);

        // 투 포인터
        int left = 0;
        int right = size - 1;

        long answer = 0;

        // 합이 0인 조합 탐색
        while (left < size && right >= 0) {

            int sum = AB[left] + CD[right];

            if (sum < 0) {
                // 합을 증가시켜야 하는 경우
                left++;
            } else if (sum > 0) {
                // 합을 감소시켜야 하는 경우
                right--;
            } else {
                // 합이 0인 경우
                int leftValue = AB[left];
                int rightValue = CD[right];

                long leftCount = 0;
                long rightCount = 0;

                // AB 배열의 중복 원소 개수
                while (left < size
                        && AB[left] == leftValue) {
                    leftCount++;
                    left++;
                }

                // CD 배열의 중복 원소 개수
                while (right >= 0
                        && CD[right] == rightValue) {
                    rightCount++;
                    right--;
                }

                // 가능한 모든 인덱스 조합 계산
                answer += leftCount * rightCount;
            }
        }

        System.out.println(answer);
    }
}