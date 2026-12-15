import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        List<List<Integer>> graph = new ArrayList<>(N + 1); // 방향 그래프
        int[] indegree = new int[N + 1]; // 진입 차수 배열

        // 인접 리스트
        for (int i = 0; i <= N; i++) {
            graph.add(new ArrayList<>());
        }

        // 간선 정보 입력 & 진입 차수 계산
        for (int i = 0; i < M; i++) {
            st = new StringTokenizer(br.readLine());

            int A = Integer.parseInt(st.nextToken());
            int B = Integer.parseInt(st.nextToken());

            // A는 B보다 앞에 위치
            graph.get(A).add(B);

            // B 진입 차수 증가
            indegree[B]++;
        }

        Queue<Integer> queue = new ArrayDeque<>(); // 위상 정렬에 사용할 큐

        // 진입 차수가 0인 정점 -> 큐 삽입
        for (int i = 1; i <= N; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        StringBuilder sb = new StringBuilder(); // 정렬 결과 저장할 sb

        // 위상 정렬
        while (!queue.isEmpty()) {
            // 큐에서 현재 정점 꺼내기
            Integer curr = queue.poll();

            // 정렬 결과에 현재 정점 추가
            sb.append(curr).append(' ');

            // 현재 정점과 연결된 다음 정점 탐색
            for (int next : graph.get(curr)) {
                // 진입 차수 1 감소 & 0 되면 큐 삽입
                if (--indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }

        System.out.println(sb.toString().trim());
    }

}