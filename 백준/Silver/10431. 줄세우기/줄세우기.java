import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        int P = Integer.parseInt(br.readLine());

        for (int p = 0; p < P; p++) {
            StringTokenizer st = new StringTokenizer(br.readLine());

            // 테스트 케이스 번호
            int T = Integer.parseInt(st.nextToken());

            // 학생 20명의 키
            int[] height = new int[20];

            for (int i = 0; i < 20; i++) {
                height[i] = Integer.parseInt(st.nextToken());
            }

            // 뒤로 물러난 걸음 수
            int count = 0;

            // 역전 쌍의 개수
            for (int i = 0; i < 20; i++) {
                for (int j = 0; j < i; j++) {
                    if (height[j] > height[i]) {
                        count++;
                    }
                }
            }

            sb.append(T).append(" ").append(count).append("\n");
        }

        System.out.print(sb);
    }

}