import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        int T = Integer.parseInt(br.readLine());

        for (int t = 0; t < T; t++) {
            int N = Integer.parseInt(br.readLine());

            String line = br.readLine();

            // 비둘기집 원리 (MBTI 같은 학생이 반드시 3명 이상 존재)
            if (N >= 33) {
                sb.append(0).append('\n');
                continue;
            }

            // 학생이 32명 이하인 경우 -> 배열 생성
            String[] mbti = new String[N];
            StringTokenizer st = new StringTokenizer(line);

            for (int i = 0; i < N; i++) {
                mbti[i] = st.nextToken();
            }

            // 최소 심리적 거리
            sb.append(solve(mbti, N)).append('\n');
        }

        System.out.println(sb);
    }

    // 세 사람 사이 최소 심리적 거리 계산
    private static int solve(String[] mbti, int N) {
        int min = Integer.MAX_VALUE;

        // 서로 다른 세 학생을 선택하는 모든 조합
        for (int i = 0; i < N - 2; i++) {
            for (int j = i + 1; j < N - 1; j++) {
                for (int k = j + 1; k < N; k++) {
                    int sum = distance(mbti[i], mbti[j]) + distance(mbti[j], mbti[k]) + distance(mbti[i], mbti[k]);

                    min = Math.min(min, sum);

                    // 최소 거리 = 0 -> 탐색 종료
                    if (min == 0) {
                        return 0;
                    }
                }
            }
        }

        return min;
    }

    // 두 사람 사이 실리적 거리 계산
    private static int distance(String a, String b) {
        int count = 0;

        for (int i = 0; i < 4; i++) {
            if (a.charAt(i) != b.charAt(i)) {
                count++;
            }
        }

        return count;
    }

}