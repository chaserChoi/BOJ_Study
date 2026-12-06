import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int score = Integer.parseInt(st.nextToken());
        int P = Integer.parseInt(st.nextToken());

        // 랭킹 리스트가 비어있는 경우
        if (N == 0) {
            System.out.println(1);
            return;
        }

        // 기존 랭킹 리스트 입력
        int[] ranking = new int[N];

        st = new StringTokenizer(br.readLine());

        for (int i = 0; i < N; i++) {
            ranking[i] = Integer.parseInt(st.nextToken());
        }

        // 랭킹 리스트에 등록할 수 없는 경우
        if (N == P && score <= ranking[N - 1]) {
            System.out.println(-1);
            return;
        }

        // 태수의 등수
        int rank = 1;

        for (int i = 0; i < N; i++) {
            if (ranking[i] > score) {
                rank++;
            } else {
                break;
            }
        }

        System.out.println(rank);
    }

}