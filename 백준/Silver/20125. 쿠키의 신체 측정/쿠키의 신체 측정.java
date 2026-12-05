import java.io.*;
import java.util.*;

public class Main {

    static int N;
    static char[][] board;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        N = Integer.parseInt(br.readLine());
        board = new char[N][N];

        for (int i = 0; i < N; i++) {
            board[i] = br.readLine().toCharArray();
        }

        int heartX = 0;
        int heartY = 0;

        // 심장 위치 찾기
        findHeart:
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                if (board[i][j] == '*') {
                    heartX = i + 1;
                    heartY = j;
                    break findHeart;
                }
            }
        }

        // 팔, 허리 길이 측정
        int leftArm = measure(heartX, heartY - 1, 0, -1);
        int rightArm = measure(heartX, heartY + 1, 0, 1);
        int waist = measure(heartX + 1, heartY, 1, 0);

        // 다리의 시작 행
        int legStartX = heartX + waist + 1;

        // 양쪽 다리 길이 측정
        int leftLeg = measure(legStartX, heartY - 1, 1, 0);
        int rightLeg = measure(legStartX, heartY + 1, 1, 0);

        // result
        System.out.println((heartX + 1) + " " + (heartY + 1));
        System.out.println(leftArm + " " + rightArm + " " + waist + " " + leftLeg + " " + rightLeg);
    }

    // 특정 좌표에서 지정된 방향으로 신체 길이 측정
    private static int measure(int x, int y, int dx, int dy) {
        int length = 0;

        while (x >= 0 && x < N && y >= 0 && y < N && board[x][y] == '*') {
            length++;

            x += dx;
            y += dy;
        }

        return length;
    }

}