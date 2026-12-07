import java.io.*;
import java.util.*;

public class Main {

    static final int SIZE = 9;
    static final int FULL = (1 << SIZE) - 1;

    static int[][] board = new int[SIZE][SIZE];

    // 행, 열, 3*3 영역 숫자 사용 상태
    static int[] row = new int[SIZE];
    static int[] col = new int[SIZE];
    static int[] box = new int[SIZE];

    // 빈칸 죄표
    static List<int[]> blanks = new ArrayList<>();

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        // 스도쿠 보드 입력 및 초기화
        for (int r = 0; r < SIZE; r++) {
            String line = br.readLine().trim();

            for (int c = 0; c < SIZE; c++) {
                int num = line.charAt(c) - '0';
                board[r][c] = num;

                if (num == 0) {
                    // 빈칸 좌표를 행 우선 순서로 저장
                    blanks.add(new int[]{r, c});
                } else {
                    // 이미 사용된 숫자를 비트마스크에 기록
                    int bit = 1 << (num - 1);
                    int b = getBoxIndex(r, c);

                    row[r] |= bit;
                    col[c] |= bit;
                    box[b] |= bit;
                }
            }
        }

        // dfs, 백트래킹
        dfs(0);

        // 스도쿠 출력
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                sb.append(board[r][c]);
            }
            sb.append('\n');
        }

        System.out.print(sb);
    }

    // dfs, 백트래킹
    private static boolean dfs(int depth) {
        // 모든 빈킨을 채운 경우
        if (depth == blanks.size()) {
            return true;
        }

        int r = blanks.get(depth)[0];
        int c = blanks.get(depth)[1];
        int b = getBoxIndex(r, c);

        // 현재 행, 열, 영역에서 사용 중인 숫자
        int used = row[r] | col[c] | box[b];

        // 현재 빈칸에 넣을 수 있는 숫자
        int available = FULL & ~used;

        while (available != 0) {
            // 가능한 숫자 중 가장 작은 숫자의 비트 추출
            int bit = available & -available;

            // 이번에 선택할 비트를 후보에서 제거
            available ^= bit;

            // 비트에 해당하는 실제 숫자
            int num = Integer.numberOfTrailingZeros(bit) + 1;

            // 숫자 배치 및 사용 처리
            board[r][c] = num;
            row[r] |= bit;
            col[c] |= bit;
            box[b] |= bit;

            // 다음 빈칸 탐색
            if (dfs(depth + 1)) {
                return true;
            }

            // 탐색 실패 시 이전 상태로 복원
            board[r][c] = 0;
            row[r] &= ~bit;
            col[c] &= ~bit;
            box[b] &= ~bit;
        }

        return false;
    }

    // 3*3 영역 인덱스 계산
    private static int getBoxIndex(int r, int c) {
        return (r / 3) * 3 + (c / 3);
    }
}