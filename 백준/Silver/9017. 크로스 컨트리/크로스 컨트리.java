import java.io.*;
import java.util.*;

public class Main {

    static final int MAX_TEAM = 200;
    static final int TEAM_SIZE = 6;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        int T = Integer.parseInt(br.readLine().trim());

        while (T-- > 0) {
            int N = Integer.parseInt(br.readLine().trim()); // 선수 수

            int[] runners = new int[N];
            int[] teamCount = new int[MAX_TEAM + 1];

            // 선수 정보 저장 & 팀별 인원수 계산
            StringTokenizer st = new StringTokenizer(br.readLine());

            for (int i = 0; i < N; i++) {
                runners[i] = Integer.parseInt(st.nextToken());
                teamCount[runners[i]]++;
            }

            // 팀별 점수 계산에 필요한 배열
            int[] finishCount = new int[MAX_TEAM + 1];
            int[] teamScore = new int[MAX_TEAM + 1];
            int[] fifthScore = new int[MAX_TEAM + 1];

            int score = 1;

            // 자격을 갖춘 선수들에게 점수 부여
            for (int team : runners) {
                // 선수가 6명이 아닌 팀 제외
                if (teamCount[team] != TEAM_SIZE) {
                    continue;
                }

                finishCount[team]++;

                // 상위 4명 점수 합산
                if (finishCount[team] <= 4) {
                    teamScore[team] += score;
                }

                // 다섯 번째 선수의 점수 별도 저장
                else if (finishCount[team] == 5) {
                    fifthScore[team] = score;
                }

                // 자격을 갖춘 선수에게만 점수 부여
                score++;
            }

            // 우승팀 결정
            int winner = -1;
            int minScore = Integer.MAX_VALUE;
            int minFifthScore = Integer.MAX_VALUE;

            for (int team = 1; team <= MAX_TEAM; team++) {
                // 자격이 없는 팀은 비교 대상에서 제외
                if (teamCount[team] != TEAM_SIZE) {
                    continue;
                }

                // 점수 합이 더 낮거나, 점수 합이 같고 다섯 번째 선수 점수가 더 낮은 경우
                if (teamScore[team] < minScore || (teamScore[team] == minScore && fifthScore[team] < minFifthScore)) {
                    winner = team;
                    minScore = teamScore[team];
                    minFifthScore = fifthScore[team];
                }
            }

            // 우승팀 번호
            bw.write(Integer.toString(winner));
            bw.newLine();
        }

        bw.flush();
        bw.close();
        br.close();
    }

}