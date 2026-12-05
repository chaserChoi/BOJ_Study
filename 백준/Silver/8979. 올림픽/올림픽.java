import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());

        // 국가별 금, 은, 동메달 정보 저장
        int[][] medals = new int[N + 1][3];

        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());

            int country = Integer.parseInt(st.nextToken());

            medals[country][0] = Integer.parseInt(st.nextToken());
            medals[country][1] = Integer.parseInt(st.nextToken());
            medals[country][2] = Integer.parseInt(st.nextToken());
        }

        // K번 국가의 메달 정보
        int targetGold = medals[K][0];
        int targetSilver = medals[K][1];
        int targetBronze = medals[K][2];

        // 기본 등수 = 1
        int rank = 1;

        for (int i = 1; i <= N; i++) {
            // 자기 자신은 비교 X
            if (i == K) {
                continue;
            }

            int gold = medals[i][0];
            int silver = medals[i][1];
            int bronze = medals[i][2];

            // 금메달 비교
            if (gold > targetGold) {
                rank++;
            }
            // 금메달이 같다면
            else if (gold == targetGold && silver > targetSilver) {
                rank++;
            }
            // 금메달 & 은메달 같다면
            else if (gold == targetGold && silver == targetSilver && bronze > targetBronze) {
                rank++;
            }
        }

        System.out.println(rank);
    }

}