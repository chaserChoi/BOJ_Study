import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine()); // 스위치 개수
        int[] switches = new int[N + 1];
        StringTokenizer st = new StringTokenizer(br.readLine());

        for (int i = 1; i <= N; i++) {
            switches[i] = Integer.parseInt(st.nextToken());
        }

        int M = Integer.parseInt(br.readLine()); // 학생 수

        // 학생별 스위치 조작
        for (int i = 0; i < M; i++) {
            st = new StringTokenizer(br.readLine());

            int gender = Integer.parseInt(st.nextToken());
            int num = Integer.parseInt(st.nextToken());

            if (gender == 1) {
                // 남학생: 받은 수의 배수에 해당하는 스위치 반전
                for (int j = num; j <= N; j += num) {
                    switches[j] = 1 - switches[j];
                }
            } else {
                // 여학생: 중심 스위치 반전
                switches[num] = 1 - switches[num];

                int left = num - 1;
                int right = num + 1;

                // 좌우 대칭 구간 탐색
                while (left >= 1 && right <= N) {
                    // 좌우 스위치의 상태가 다르면 종료
                    if (switches[left] != switches[right]) {
                        break;
                    }

                    // 좌우 스위치 상태 반전
                    switches[left] = 1 - switches[left];
                    switches[right] = 1 - switches[right];

                    // 탐색 범위 확장
                    left--;
                    right++;
                }
            }
        }

        StringBuilder sb = new StringBuilder();

        for (int i = 1; i <= N; i++) {
            sb.append(switches[i]);

            // 한 줄에 20개씩
            if (i % 20 == 0 || i == N) {
                sb.append('\n');
            } else {
                sb.append(' ');
            }
        }

        System.out.println(sb);
    }

}