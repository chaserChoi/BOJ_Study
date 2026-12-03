import java.io.*;
import java.util.*;

public class Main {

    static int N ,K;
    static int[] belt;
    static boolean[] robot;

    static int zeroCount = 0;
    static int step = 0;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        K = Integer.parseInt(st.nextToken());

        belt = new int[2 * N];
        robot = new boolean[N];

        // 벨트 초기 내구도 입력
        st = new StringTokenizer(br.readLine());

        for (int i = 0; i < 2 * N; i++) {
            belt[i] = Integer.parseInt(st.nextToken());
        }

        // 시뮬레이션
        while (zeroCount < K) {
            step++;

            rotate();
            moveRobot();
            putRobot();
        }

        System.out.println(step);
    }


    // 1. 벨트와 로봇을 한 칸 회전
    private static void rotate() {
        // 벨트 회전
        int last = belt[2 * N - 1];

        for (int i = 2 * N - 1; i > 0; i--) {
            belt[i] = belt[i - 1];
        }

        belt[0] = last;

        // 로봇 회전
        for (int i = N - 1; i > 0; i--) {
            robot[i] = robot[i - 1];
        }

        // 올리는 위치 초기화
        robot[0] = false;

        // 내리는 위치에 도달한 로봇 제거
        robot[N - 1] = false;
    }

    // 2. 가장 먼저 올라간 로봇부터 이동
    private static void moveRobot() {
        for (int i = N - 2; i >= 0; i--) {
            /**
             * 현재 칸에 로봇 있고,
             * 다음 칸에 로봇이 없으며,
             * 다음 칸의 내구도가 1 이상인 경우
             */
            if (robot[i] && !robot[i + 1] && belt[i + 1] > 0) {
                // 로봇 이동
                robot[i] = false;
                robot[i + 1] = true;

                // 내구도 감소
                decreaseDurability(i + 1);
            }
        }

        // 내리는 위치에 도달한 로봇 제거
        robot[N - 1] = false;
    }

    // 3. 올리는 위치에 새로운 로봇 추가
    private static void putRobot() {
        if (belt[0] > 0) {
            robot[0] = true;

            // 내구도 감소
            decreaseDurability(0);
        }
    }

    // 내구도 감소 및 내구도가 0인 칸 개수 갱신
    private static void decreaseDurability(int index) {
        belt[index]--;

        if (belt[index] == 0) {
            zeroCount++;
        }
    }
}