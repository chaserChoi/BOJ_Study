import java.io.*;
import java.util.*;

public class Main {

    static int N;
    static int[][] board;

    // 학생별 좋아하는 학생 목록
    static List<Set<Integer>> likes = new ArrayList<>();

    // 4방향
    static int[] dr = {-1, 1, 0, 0};
    static int[] dc = {0, 0, -1, 1};

    // 인접한 좋아하는 학생 수에 따른 만족도
    static int[] score = {0, 1, 10, 100, 1000};

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        N = Integer.parseInt(br.readLine().trim());

        board = new int[N][N];

        // 학생 번호는 1 ~ N*N번까지 존재
        for (int i = 0; i <= N * N; i++) {
            likes.add(new HashSet<>());
        }

        // 입력 순서대로 학생 배치
        for (int i = 0; i < N * N; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());

            int student = Integer.parseInt(st.nextToken());

            for (int j = 0; j < 4; j++) {
                likes.get(student).add(
                        Integer.parseInt(st.nextToken())
                );
            }

            placeStudent(student);
        }
        // 모든 학생의 만족도 합 출력
        System.out.println(calculateSatisfaction());
    }

    private static void placeStudent(int student) {
        int bestR = -1;
        int bestC = -1;
        int maxLike = -1;
        int maxEmpty = -1;

        // 행, 열 번호 오름차순으로 탐색
        for (int r = 0; r < N; r++) {
            for (int c = 0; c < N; c++) {
                // 이미 학생이 앉아 있는 자리 제외
                if (board[r][c] != 0) {
                    continue;
                }

                int likeCount = 0;
                int emptyCount = 0;

                // 상하좌우 인접한 칸 탐색
                for (int d = 0; d < 4; d++) {
                    int nr = r + dr[d];
                    int nc = c + dc[d];

                    if (!isInRange(nr, nc)) {
                        continue;
                    }

                    int neighbor = board[nr][nc];

                    // 인접한 빈자리 개수
                    if (neighbor == 0) {
                        emptyCount++;
                    }

                    // 인접한 좋아하는 학생 수
                    else if (likes.get(student).contains(neighbor)) {
                        likeCount++;
                    }
                }

                // 1. 좋아하는 학생이 가장 많은 자리
                // 2. 인접한 빈자리가 가장 많은 자리
                // 3. 4. 행, 열 번호가 가장 작은 자리
                if (likeCount > maxLike || (likeCount == maxLike && emptyCount > maxEmpty)) {
                    maxLike = likeCount;
                    maxEmpty = emptyCount;

                    bestR = r;
                    bestC = c;
                }
            }
        }

        // 최적의 자리에 현재 학생 배치
        board[bestR][bestC] = student;
    }

    // 전체 학생의 만족도 계한

    private static int calculateSatisfaction() {
        int total = 0;

        for (int r = 0; r < N; r++) {
            for (int c = 0; c < N; c++) {
                int student = board[r][c];
                int likeCount = 0;

                for (int d = 0; d < 4; d++) {
                    int nr = r + dr[d];
                    int nc = c + dc[d];

                    if (!isInRange(nr, nc)) {
                        continue;
                    }

                    if (likes.get(student).contains(board[nr][nc])) {
                        likeCount++;
                    }
                }

                total += score[likeCount];
            }
        }

        return total;
    }

    // 교실 범위 확인
    private static boolean isInRange(int r, int c) {
        return r >= 0 && r < N && c >= 0 && c < N;
    }
}