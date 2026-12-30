import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine());

        int[] lis = new int[N];
        int length = 0;

        for (int i = 0; i < N; i++) {
            int num = Integer.parseInt(st.nextToken());

            // 현재 원소가 마지막 원소보다 크면 추가
            if (length == 0 || lis[length - 1] < num) {
                lis[length++] = num;
            } else {
                // Lower Bound를 이용 => 교체할 위치 탐색
                int index = lowerBound(lis, length, num);

                lis[index] = num;
            }
        }

        System.out.println(length);
    }

    // target 이상인 최초의 원소 위치 반환
    private static int lowerBound(int[] arr, int length, int target) {
        int left = 0;
        int right = length;

        while (left < right) {
            int mid = left + (right - left) / 2;

            if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }

        return left;
    }

}