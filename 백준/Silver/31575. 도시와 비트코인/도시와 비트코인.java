import java.io.*;
import java.util.*;

public class Main {

    static boolean bfs(int[][] map, int M, int N) {
        // 방문 여부 저장
        boolean[][] visited = new boolean[M][N];

        // 이동 방향
        int[] dr = {0, 1};
        int[] dc = {1, 0};

        // bfs에 사용할 큐
        Queue<int[]> queue = new ArrayDeque<>();

        // 출발 위치 삽입 및 방문 처리
        queue.offer(new int[]{0, 0});
        visited[0][0] = true;

        while (!queue.isEmpty()) {
            // 현재 위치 꺼내기
            int[] curr = queue.poll();

            int r = curr[0];
            int c = curr[1];

            // 거래소에 도착한 경우
            if (r == M - 1 && c == N - 1) {
                return true;
            }

            // 오른쪽과 아래쪽 탐색
            for (int d = 0; d < 2; d++) {
                int nr = r + dr[d];
                int nc = c + dc[d];

                // 배열 범위 검사
                if (nr < 0 || nr >= M || nc < 0 || nc >= N) {
                    continue;
                }

                // 건물이거나 이미 방문한 칸인 경우
                if (map[nr][nc] == 0 || visited[nr][nc]) {
                    continue;
                }

                // 방문 처리 및 큐 삽입
                visited[nr][nc] = true;
                queue.offer(new int[]{nr, nc});
            }
        }

        return false; // 거래소에 도착할 수 없는 경우
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken()); // 도시 가로 크기
        int M = Integer.parseInt(st.nextToken()); // 도시 세로 크기

        int[][] map = new int[M][N]; // 도시 정보

        // 도시 정보 입력
        for (int r = 0; r < M; r++) {
            st = new StringTokenizer(br.readLine());

            for (int c = 0; c < N; c++) {
                map[r][c] = Integer.parseInt(st.nextToken());
            }
        }

        // bfs
        System.out.println(bfs(map, M, N) ? "Yes" : "No");

    }
}