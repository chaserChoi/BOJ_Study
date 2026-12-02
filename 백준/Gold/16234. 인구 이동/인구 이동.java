import java.io.*;
import java.util.*;

public class Main {

    static int N, L, R;

    static int[][] map;
    static boolean[][] visited;
    static int[] queue;

    // 4방향
    static final int[] dr = {-1, 1, 0, 0};
    static final int[] dc = {0, 0, -1, 1};

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        L = Integer.parseInt(st.nextToken());
        R = Integer.parseInt(st.nextToken());

        map = new int[N][N];
        queue = new int[N * N];

        // 인구수 입력
        for (int r = 0; r < N; r++) {
            st = new StringTokenizer(br.readLine());

            for (int c = 0; c < N; c++) {
                map[r][c] = Integer.parseInt(st.nextToken());
            }
        }

        int days = 0;

        while (true) {
            // 새로운 날짜의 방문 배열 초기화
            visited = new boolean[N][N];

            boolean moved = false;

            // 모든 나라 순회
            for (int r = 0; r < N; r++) {
                for (int c = 0; c < N; c++) {
                    if (visited[r][c]) {
                        continue;
                    }

                    // bfs 통해 인구 이동 여부 확인
                    if (bfs(r, c)) {
                        moved = true;
                    }
                }
            }

            // 인구 이동이 없다면 종료
            if (!moved) {
                break;
            }

            days++;
        }

        System.out.println(days);
    }

    private static boolean bfs(int sr, int sc) {
        int head = 0;
        int tail = 0;

        // 시작 나라 방문 처리
        queue[tail++] = sr * N + sc;
        visited[sr][sc] = true;

        int sum = map[sr][sc];

        // bfs
        while (head < tail) {
            int cur = queue[head++];

            int r = cur / N;
            int c = cur % N;

            for (int d = 0; d < 4; d++) {
                int nr = r + dr[d];
                int nc = c + dc[d];

                // 범위 확인
                if (nr < 0 || nr >= N || nc < 0 || nc >= N) {
                     continue;
                }

                // 방문 여부 확인
                if (visited[nr][nc]) {
                    continue;
                }

                // 두 나라 인구 차이
                int diff = Math.abs(map[r][c] - map[nr][nc]);

                // 국경선을 열 수 없는 경우
                if (diff < L || diff > R) {
                    continue;
                }

                // 연합에 추가
                visited[nr][nc] = true;
                queue[tail++] = nr * N + nc;

                sum += map[nr][nc];
            }
        }

        // 연합에 나라가 하나뿐이면 인구 이동 X
        if (tail == 1) {
            return false;
        }

        // 연합의 평균 인구수 계산
        int average = sum / tail;

        // 연합에 포함된 모든 나라의 인구수 갱신
        for (int i = 0; i < tail; i++) {
            int r = queue[i] / N;
            int c = queue[i] % N;

            map[r][c] = average;
        }

        return true;
    }

}