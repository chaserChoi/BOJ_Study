import java.io.*;
import java.util.*;

public class Main {

    static int N, M;
    static int[][] A;
    static boolean[][] visited;

    // 8방향
    static int[] dr = {0, 0, -1, -1, -1, 0, 1, 1, 1};
    static int[] dc = {0, -1, -1, 0, 1, 1, 1, 0, -1};

    static List<int[]> clouds = new ArrayList<>();

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());

        A = new int[N][N];

        // 바구니의 초기 물의 양 입력
        for (int r = 0; r < N; r++) {
            st = new StringTokenizer(br.readLine());

            for (int c = 0; c < N; c++) {
                A[r][c] = Integer.parseInt(st.nextToken());
            }
        }

        // 초기 구름 생성
        clouds.add(new int[]{N - 1, 0});
        clouds.add(new int[]{N - 1, 1});
        clouds.add(new int[]{N - 2, 0});
        clouds.add(new int[]{N - 2, 1});

        // N번의 이동 명령 수행
        for (int i = 0; i < M; i++) {
            st = new StringTokenizer(br.readLine());

            int d = Integer.parseInt(st.nextToken());
            int s = Integer.parseInt(st.nextToken());

            // 이번 이동에서 구름이 사라진 위치 기록
            visited = new boolean[N][N];

            moveAndRain(d, s);
            copyWater();
            createClouds();
        }

        // 전체 물의 양
        System.out.println(getTotalWater());
    }

    // 1~3. 구름 이동, 비 내리기, 사라진 구름 위치 기록
    private static void moveAndRain(int d, int s) {
        s %= N;

        for (int[] cloud : clouds) {
            int r = cloud[0];
            int c = cloud[1];

            // 격자의 경계를 순환하며 이동
            int nr = (r + dr[d] * s + N) % N;
            int nc = (c + dc[d] * s + N) % N;

            // 이동한 구름의 좌표 갱신
            cloud[0] = nr;
            cloud[1] = nc;

            // 비 내리기
            A[nr][nc]++;

            // 구름이 사라진 위치 기록
            visited[nr][nc] = true;
        }
    }

    // 4. 물복사버그 마법
    private static void copyWater() {
        for (int[] cloud : clouds) {
            int r = cloud[0];
            int c = cloud[1];

            int count = 0;

            // 대각선 4방향 확인
            for (int d = 2; d <= 8; d += 2) {
                int nr = r + dr[d];
                int nc = c + dc[d];

                // 물복사버그는 경계를 넘어가지 않음
                if (nr < 0 || nr >= N || nc < 0 || nc >= N) {
                    continue;
                }

                // 물이 있는 바구니의 개수 계산
                if (A[nr][nc] > 0) {
                    count++;
                }
            }

            A[r][c] += count;
        }
    }

    // 5. 새로운 구름 생성
    private static void createClouds() {
        // 기존 구름 제거
        clouds.clear();

        for (int r = 0; r < N; r++) {
            for (int c = 0; c < N; c++) {
                // 물이 2 이상 & 구름이 사라진 위치가 아닌 경우
                if (A[r][c] >= 2 && !visited[r][c]) {
                    A[r][c] -= 2;
                    clouds.add(new int[]{r, c});
                }
            }
        }
    }

    // 전체 바구니 물의 양 계산
    private static int getTotalWater() {
        int sum = 0;

        for (int r = 0; r < N; r++) {
            for (int c = 0; c < N; c++) {
                sum += A[r][c];
            }
        }

        return sum;
    }
}