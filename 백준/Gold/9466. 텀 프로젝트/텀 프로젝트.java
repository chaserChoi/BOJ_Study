import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        int T = Integer.parseInt(br.readLine());

        while (T-- > 0) {
            int n = Integer.parseInt(br.readLine());

            int[] selected = new int[n + 1];
            int[] indegree = new int[n + 1];

            StringTokenizer st = new StringTokenizer(br.readLine());

            // 학생의 선택 정보 및 진입 차수 저장
            for (int i = 1; i <= n; i++) {
                selected[i] = Integer.parseInt(st.nextToken());
                indegree[selected[i]]++;
            }

            // 배열 기반 큐
            int[] queue = new int[n];
            int front = 0;
            int rear = 0;

            // 진입 차수가 0인 학생 => 큐 삽입
            for (int i = 1; i <= n; i++) {
                if (indegree[i] == 0) {
                    queue[rear++] = i;
                }
            }

            int count = 0;

            // 위상 정렬 => 사이클 외부 정점 제거
            while (front < rear) {
                int curr = queue[front++];
                int next = selected[curr];

                count++; // 팀에 속하지 못한 학생

                indegree[next]--; // 현재 학생 제거 & 다음 학생의 진입 차수 감소

                // 진입 차수 = 0 => 큐 삽입
                if (indegree[next] == 0) {
                    queue[rear++] = next;
                }
            }

            sb.append(count).append('\n');
        }

        System.out.print(sb);
    }

}