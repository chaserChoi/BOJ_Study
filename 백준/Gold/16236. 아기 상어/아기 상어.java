import java.io.*;
import java.util.*;

public class Main {

    static int N;
    static int[][] map;

    // 상하좌우
    static final int[] dr = {-1, 1, 0, 0};
    static final int[] dc = {0, 0, -1, 1};

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        N = Integer.parseInt(br.readLine().trim());

        map = new int[N][N];

        // 아기 상어 초기 위치
        int sr = 0;
        int sc = 0;

        for (int i = 0; i < N; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());

            for (int j = 0; j < N; j++) {
                map[i][j] = Integer.parseInt(st.nextToken());

                // 아기 상어 초기 위치 저장
                if (map[i][j] == 9) {
                    sr = i;
                    sc = j;

                    // 아기 상어 위치를 빈 칸으로 변경
                    map[i][j] = 0;
                }
            }
        }

        int size = 2; // 아기 상어 크기
        int eaten = 0; // 현재 크기에서 먹은 물고기 수
        int time = 0; // 누적 이동 시간

        while (true) {
            // 먹을 물고기 탐색
            int[] fish = bfs(sr, sc, size);

            // 더 이상 먹을 수 있는 물고기 없다면 => 종료
            if (fish == null) {
                break;
            }

            // 아기 상어 위치 갱신
            sr = fish[0];
            sc = fish[1];

            // 이동 시간 누적
            time += fish[2];

            // 물고기 제거
            map[sr][sc] = 0;

            // 먹은 물고기 수 증가
            eaten++;

            // 아기 상어 성장
            if (eaten == size) {
                size++;
                eaten = 0;
            }
        }

        System.out.println(time);
    }

    // 먹을 수 있는 가장 가까운 물고기 탐색
    private static int[] bfs(int sr, int sc, int size) {
        int[][] dist = new int[N][N]; // 최단 거리 및 방문 여부 관리

        for (int i = 0; i < N; i++) {
            Arrays.fill(dist[i], -1);
        }

        Queue<int[]> queue = new ArrayDeque<>();

        queue.offer(new int[]{sr, sc});
        dist[sr][sc] = 0;

        // 최적의 물고가 정보
        int bestR = -1;
        int bestC = -1;
        int bestDist = Integer.MAX_VALUE;

        while (!queue.isEmpty()) {
            int[] curr = queue.poll();

            int r = curr[0];
            int c = curr[1];
            int d = dist[r][c];

            // 이미 발견한 물고기보다 멀다면 => 탐색 종료
            if (d > bestDist) {
                break;
            }

            // 현재 위치에 먹을 수 잇는 물고기 존재
            if (map[r][c] > 0 && map[r][c] < size) {
                // 거리 -> 행 -> 열 순서로 비교
                if (d < bestDist ||
                        (d == bestDist &&
                                (r < bestR ||
                                        (r == bestR && c < bestC)))) {
                    bestR = r;
                    bestC = c;
                    bestDist = d;
                }
            }

            // 같은 거리 후보는 비교하되 더 먼 위치까지 탐색하지 않음
            if (d == bestDist) {
                continue;
            }

            // 상하좌우 탐색
            for (int i = 0; i < 4; i++) {
                int nr = r + dr[i];
                int nc = c + dc[i];

                // 배열의 범위를 벗어난 경우
                if (nr < 0 || nr >= N || nc < 0 || nc >= N) {
                    continue;
                }

                // 이미 방문한 경우
                if (dist[nr][nc] != -1) {
                    continue;
                }

                // 아기 상어보다 큰 물고기가 있는 경우
                if (map[nr][nc] > size) {
                    continue;
                }

                // 최단 거리 저장 및 큐 삽입
                dist[nr][nc] = d + 1;
                queue.offer(new int[]{nr, nc});
            }
        }

        // 먹을 수 잇는 물고기가 없는 경우
        if (bestR == -1) {
            return null;
        }

        // 물고기의 행, 열, 최단 거리 반환
        return new int[]{bestR, bestC, bestDist};
    }
}