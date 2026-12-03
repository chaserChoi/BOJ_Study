import java.io.*;
import java.util.*;

public class Main {

    static final int MAX = 100;
    static final int BASE = 101;

    static int r, c, k;
    static int rows = 3, cols = 3;

    static int[][] A = new int[MAX][MAX];

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        // 배열의 인덱스를 0부터 시작하도록 변환
        r = Integer.parseInt(st.nextToken()) - 1;
        c = Integer.parseInt(st.nextToken()) - 1;
        k = Integer.parseInt(st.nextToken());

        // 초기 배열 입력
        for (int i = 0; i < 3; i++) {
            st = new StringTokenizer(br.readLine());

            for (int j = 0; j < 3; j++) {
                A[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        // 0 ~ 100초까지 시뮬레이션
        for (int time = 0; time <= 100; time++) {
            // 목표 조건 확인
            if (A[r][c] == k) {
                System.out.println(time);
                return;
            }

            // 101번째 연산 방지
            if (time == 100) {
                break;
            }

            // 행과 열의 개수에 따라 연산 선택
            operate(rows >= cols);
        }

        System.out.println(-1);
    }

    private static void operate(boolean isR) {
        int[][] next = new int[MAX][MAX];

        // R 연산: rows개의 행을 탐색
        // C 연산: cols개의 열을 탐색
        int outer = isR ? rows : cols;
        int inner = isR ? cols : rows;

        int maxLength = 0;

        int[] count = new int[MAX + 1];
        int[] sorted = new int[MAX];

        for (int i = 0; i < outer; i++) {
            // 등장 횟수 초기화
            Arrays.fill(count, 0);

            // 1. 숫자의 등장 횟수 계산
            for (int j = 0; j < inner; j++) {
                int num = isR ? A[i][j] : A[j][i];

                // 0은 무시
                if (num != 0) {
                    count[num]++;
                }
            }

            // 2. 등장 횟수와 숫자를 하나의 정수로 인코딩
            int size = 0;

            for (int num = 1; num <= MAX; num++) {
                if (count[num] > 0) {
                    sorted[size++] = count[num] * BASE + num;
                }
            }

            // 3. 등장 횟수 오름차순, 숫자 오름차순 정렬
            Arrays.sort(sorted, 0, size);

            // 최대 50개의 쌍만 저장
            int limit = Math.min(size, MAX / 2);
            int idx = 0;

            // 4. 정렬 결과를 새로운 배열에 저장
            for (int j = 0; j < limit; j++) {
                int num = sorted[j] % BASE;
                int cnt = sorted[j] / BASE;

                if (isR) {
                    next[i][idx++] = num;
                    next[i][idx++] = cnt;
                } else {
                    next[idx++][i] = num;
                    next[idx++][i] = cnt;
                }
            }

            // 가장 긴 행 또는 열의 길이 갱신
            maxLength = Math.max(maxLength, idx);
        }

        // 5. 새로운 배열로 교체
        A = next;

        // 6. 행 또는 열의 크기 갱신
        if (isR) {
            cols = maxLength;
        } else {
            rows = maxLength;
        }
    }

}