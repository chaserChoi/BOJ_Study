import java.io.*;
import java.util.*;

public class Main {
    static int N;
    static int[] numbers;
    static int[] operators = new int[4];
    
    static int max = Integer.MIN_VALUE;
    static int min = Integer.MAX_VALUE;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        N = Integer.parseInt(br.readLine());
        numbers = new int[N];
        
        // 수열 입력
        StringTokenizer st = new StringTokenizer(br.readLine());
        
        for (int i = 0; i < N; i++) {
            numbers[i] = Integer.parseInt(st.nextToken());
        }
        
        // 연산자 계수 입력
        st = new StringTokenizer(br.readLine());

        for (int i = 0; i < 4; i++) {
            operators[i] = Integer.parseInt(st.nextToken());
        }
        
        // 첫 번째 수부터 DFS 시작
        dfs(1, numbers[0]);
        
        // 최댓값과 최솟값 출력
        System.out.println(max);
        System.out.println(min);
    }

    private static void dfs(int depth, int result) {
        // 모든 연산을 완료한 경우
        if (depth == N) {
            max = Math.max(max, result);
            min = Math.min(min, result);
            return;
        }

        // 4가지 연산자 탐색
        for (int i = 0; i < 4; i++) {
            // 사용할 수 잇는 연산자가 없는 경우
            if (operators[i] == 0) {
                continue;
            }

            // 연산자 사용
            operators[i]--;

            switch (i) {
                case 0: // 덧셈
                    dfs(depth + 1, result + numbers[depth]);
                    break;
                case 1: // 뺄셈
                    dfs(depth + 1, result - numbers[depth]);
                    break;
                case 2: // 곱셈
                    dfs(depth + 1, result * numbers[depth]);
                    break;
                case 3: // 나눗셈
                    dfs(depth + 1, result / numbers[depth]);
                    break;
            }

            // backtracking: 사용한 연산자 복구
            operators[i]++;
        }
    }


}