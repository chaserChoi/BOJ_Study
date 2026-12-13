import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        int T = Integer.parseInt(br.readLine().trim());

        while (T-- > 0) {
            StringTokenizer st = new StringTokenizer(br.readLine());

            int N = Integer.parseInt(st.nextToken());
            int K = Integer.parseInt(st.nextToken());

            // 각 건물 건설 시간
            int[] time = new int[N + 1];

            // 각 건물 진입 차수
            int[] indegree = new int[N + 1];

            // 각 건물 최소 건설 완료 시간
            int[] dp = new int[N + 1];

            // 인접 리스트
            List<List<Integer>> graph = new ArrayList<>(N + 1);

            for (int i = 0; i <= N; i++) {
                graph.add(new ArrayList<>());
            }

            // 건설 시간 입력 & DP 초기화
            st = new StringTokenizer(br.readLine());

            for (int i = 1; i <= N; i++) {
                time[i] = Integer.parseInt(st.nextToken());
                dp[i] = time[i];
            }

            // 건설 순서
            for (int i = 0; i < K; i++) {
                st = new StringTokenizer(br.readLine());

                int x = Integer.parseInt(st.nextToken());
                int y = Integer.parseInt(st.nextToken());

                // x번 건물을 완성해야 y번 건설 가능
                graph.get(x).add(y);

                // y번 건물의 진입 차수 증가
                indegree[y]++;
            }

            // 목표 건물
            int W = Integer.parseInt(br.readLine().trim());

            // 위상 정렬에 사용할 queue
            Queue<Integer> queue = new ArrayDeque<>();

            // 선행 건물이 없는 건물들을 큐 삽입
            for (int i = 1; i <= N; i++) {
                if (indegree[i] == 0) {
                    queue.offer(i);
                }
            }

            // 위상 정렬 + dp
            while (!queue.isEmpty()) {
                Integer cur = queue.poll();

                // 목표 건물의 pd값 확정 => 종료
                if (cur == W) {
                    break;
                }

                // 현재 건물과 연결된 다음 건물 탐색
                for (int next : graph.get(cur)) {
                    // 선행 건물 중 가장 늦은 완료 시간 반영
                    dp[next] = Math.max(dp[next], dp[cur] + time[next]);

                    // 진입 차수 감소
                    indegree[next]--;

                    // 모든 선행 건물이 처리 => 큐 삽입
                    if (indegree[next] == 0) {
                        queue.offer(next);
                    }
                }
            }

            sb.append(dp[W]).append('\n');
        }

        System.out.print(sb);
    }

}