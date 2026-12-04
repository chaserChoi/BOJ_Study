import java.io.*;
import java.util.*;

public class Main {
    static int N;
    static int[][] S;
    static boolean[] visited;

    static int min = Integer.MAX_VALUE;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        N = Integer.parseInt(br.readLine());

        S = new int[N][N];
        visited = new boolean[N];

        // 능력치 입력
        for (int i = 0; i < N; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());

            for (int j = 0; j < N; j++) {
                S[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        // 첫번째 사람을 스타트 팀으로 고정
        visited[0] = true;

        // DFS 시작
        dfs(1, 1);

        // 능력치 차이의 최솟값
        System.out.println(min);
    }

    private static void dfs(int start, int depth) {
        // 최솟값 = 0 => 더 이상 탐색할 필요 없음
        if (min == 0) {
            return;
        }

        // 스타트 팀의 인원이 N/2명이 된 경우
        if (depth == N / 2) {
            calculate();
            return;
        }

        // 추가로 선택해야 하는 인원수
        int remaining = N / 2 - depth;

        // 조합 탐색 및 가지치기
        for (int i = start; i <= N - remaining; i++) {
            // 스타트 팀에 포함
            visited[i] = true;

            // 다음 사람 포함
            dfs(i + 1, depth + 1);

            // backtracking (선택 상태 복구)
            visited[i] = false;

            // 최솟값 = 0 => 반복문 종료
            if (min == 0) {
                return;
            }
        }
    }

    private static void calculate() {
        int startTeam = 0;
        int linkTeam = 0;

        // 모든 사람의 쌍 탐색
        for (int i = 0; i < N - 1; i++) {
            for (int j = i + 1; j < N; j++) {
                // 두 사람이 모두 스타트 팀인 경우
                if (visited[i] && visited[j]) {
                    startTeam += S[i][j] + S[j][i];
                }

                // 두 사람이 모두 링크 팀인 경우
                else if (!visited[i] && !visited[j]) {
                    linkTeam += S[i][j] + S[j][i];
                }
            }
        }

        // 두 팀의 능력이 차이 계산
        int diff = Math.abs(startTeam - linkTeam);

        // min update
        min = Math.min(min, diff);
    }


}