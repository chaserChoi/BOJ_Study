import java.io.*;
import java.util.*;

public class Main {
    static final int GEAR_COUNT = 4;
    static final int TOOTH_COUNT = 8;

    static int[][] gears = new int[GEAR_COUNT][TOOTH_COUNT];

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        // 1. 톱니바퀴 초기 상태 입력
        for (int i = 0; i < GEAR_COUNT; i++) {
            String line = br.readLine();

            for (int j = 0; j < TOOTH_COUNT; j++) {
                gears[i][j] = line.charAt(j) - '0';
            }
        }

        // 2. 회전 횟수 입력
        int K = Integer.parseInt(br.readLine());

        // 3. 회전 명령 수행
        for (int i = 0; i < K; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());

            int num = Integer.parseInt(st.nextToken()) - 1;
            int dir = Integer.parseInt(st.nextToken());

            simulate(num, dir);
        }

        // 4. 최종 점수 계산 및 출력
        int score = 0;

        for (int i = 0; i < GEAR_COUNT; i++) {
            score += gears[i][0] * (1 << i);
        }

        System.out.println(score);
    }

    // 회전 명령 시뮬레이션
    private static void simulate(int num, int dir) {
        // 0: 회전 X
        // 1: 시계 방향
        // 2: 반시계 방향
        int[] directions = new int[GEAR_COUNT];

        directions[num] = dir;

        // 1. 왼쪽 톱니바퀴들의 회전 방향 결정
        for (int i = num - 1; i >= 0; i--) {
            if (gears[i][2] != gears[i + 1][6]) {
                directions[i] = -directions[i + 1];
            } else {
                break;
            }
        }

        // 2. 오른쪽 톱니바퀴들의 회전 방향 결정
        for (int i = num + 1; i < GEAR_COUNT; i++) {
            if (gears[i - 1][2] != gears[i][6]) {
                directions[i] = -directions[i - 1];
            } else {
                break;
            }
        }

        // 3. 모든 회전 방향이 결정된 후 실제 회전
        for (int i = 0; i < GEAR_COUNT; i++) {
            if (directions[i] != 0) {
                rotate(i, directions[i]);
            }
        }
    }

    // 개별 톱니바퀴 회전
    private static void rotate(int num, int dir) {
        if (dir == 1) {
            // 시계 방향 회전
            int temp = gears[num][TOOTH_COUNT - 1];

            for (int i = TOOTH_COUNT - 1; i > 0; i--) {
                gears[num][i] = gears[num][i - 1];
            }
            gears[num][0] = temp;
        } else if (dir == -1) {
            // 반시계 방향 회전
            int temp = gears[num][0];

            for (int i = 0; i < TOOTH_COUNT - 1; i++) {
                gears[num][i] = gears[num][i + 1];
            }

            gears[num][TOOTH_COUNT - 1] = temp;
        }
    }

}