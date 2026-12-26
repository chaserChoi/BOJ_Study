import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        StringBuilder sb = new StringBuilder();

        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        List<Integer>[] graph = new ArrayList[N + 1]; // 인접 리스트
        int[] indegree = new int[N + 1]; // 진입 차수 배열

        for (int i = 1; i <= N; i++) {
            graph[i] = new ArrayList<>();
        }

        // 선행 관계
        for (int i = 0; i < M; i++) {
            st = new StringTokenizer(br.readLine());

            int A = Integer.parseInt(st.nextToken());
            int B = Integer.parseInt(st.nextToken());

            graph[A].add(B);
            indegree[B]++;
        }

        PriorityQueue<Integer> pq = new PriorityQueue<>(); // 최소 힙 기반 우선순위 큐

        // 진입 차수가 0인 문제
        for (int i = 1; i <= N; i++) {
            if (indegree[i] == 0) {
                pq.offer(i);
            }
        }

        // 위상 정렬
        while (!pq.isEmpty()) {
            // 현재 풀 수 있는 가장 쉬운 문제 선택
            int curr = pq.poll();

            sb.append(curr).append(' ');

            // 연결된 다음 문제들의 진입 차수 감소
            for (int next : graph[curr]) {
                indegree[next]--;

                // 모든 선행 문제 풀었다면 큐 삽입
                if (indegree[next] == 0) {
                    pq.offer(next);
                }
            }
        }

        System.out.println(sb);
    }

}