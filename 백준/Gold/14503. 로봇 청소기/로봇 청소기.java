import java.io.*;
import java.util.*;

public class Main {
    static int N, M;
    static int[][] map;

    // 4방향
    static final int[] dr = {-1, 0, 1, 0};
    static final int[] dc = {0, 1, 0, -1};

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());

        st = new StringTokenizer(br.readLine());

        int r = Integer.parseInt(st.nextToken());
        int c = Integer.parseInt(st.nextToken());
        int d = Integer.parseInt(st.nextToken());

        map = new int[N][M];

        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());

            for (int j = 0; j < M; j++) {
                map[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        System.out.println(clean(r, c, d));
    }

    private static int clean(int r, int c, int d) {
        int count = 0;

        while (true) {
            // 1. 현재 칸이 청소되지 않았다면
            if (map[r][c] == 0) {
                map[r][c] = 2;
                count++;
            }

            boolean moved = false;

            // 2. 반시계 방향으로 회전하며 빈 칸 탐색
            for (int i = 0; i < 4; i++) {
                d = (d + 3) % 4;

                int nr = r + dr[d];
                int nc = c + dc[d];

                // 청소되지 않은 빈 칸이면
                if (map[nr][nc] == 0) {
                    r = nr;
                    c = nc;
                    moved = true;
                    break;
                }
            }

            // 3. 주변에 청소되지 않은 빈 칸이 없는 경우
            if (!moved) {
                // 현재 방향의 반대 방향
                int back = (d + 2) % 4;

                int nr = r + dr[back];
                int nc = c + dc[back];

                // 뒤쪽이 벽이라면
                if (map[nr][nc] == 1) {
                    break;
                }

                // 바라보는 방향을 유지한 채 후진
                r = nr;
                c = nc;
            }
        }

        return count;
    }

}