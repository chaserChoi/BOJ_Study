import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        List<List<Integer>> graph = new ArrayList<>(); // 인접 리스트
        int[] indegree = new int[N + 1]; // 진입 차수 배열

        for (int i = 0; i <= N; i++) {
            graph.add(new ArrayList<>());
        }

        // 보조 pd가 정한 출연 순서 => 방향 그래프
        for (int i = 0; i < M; i++) {
            st = new StringTokenizer(br.readLine());

            int K = Integer.parseInt(st.nextToken());

            if (K == 0) {
                continue;
            }

            int prev = Integer.parseInt(st.nextToken());

            for (int j = 1; j < K; j++) {
                int next = Integer.parseInt(st.nextToken());

                // 선행 가수 -> 후행 가수
                graph.get(prev).add(next);

                // 후행 가수의 진입 차수 증가
                indegree[next]++;

                prev = next;
            }
        }

        // 진입 차수 = 0인 기수 => 큐 삽입
        Queue<Integer> queue = new ArrayDeque<>();

        for (int i = 1; i <= N; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        List<Integer> result = new ArrayList<>();

        // 위상 정렬 수행
        while (!queue.isEmpty()) {
            int curr = queue.poll();

            result.add(curr);

            for (int next : graph.get(curr)) {
                indegree[next]--;

                if (indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }

        // 사이클 존재 여부 확인
        if (result.size() != N) {
            System.out.println(0);
            return;
        }

        // 위상 정렬 결과
        StringBuilder sb = new StringBuilder();

        for (int singer : result) {
            sb.append(singer).append('\n');
        }

        System.out.print(sb);
    }

}