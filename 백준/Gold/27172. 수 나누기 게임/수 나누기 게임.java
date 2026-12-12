import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());

        int[] cards = new int[N];
        int max = 0;

        StringTokenizer st = new StringTokenizer(br.readLine());

        // 카드 입력 및 최댓값 확인
        for (int i = 0; i < N; i++) {
            cards[i] = Integer.parseInt(st.nextToken());
            max = Math.max(max, cards[i]);
        }

        boolean[] exists = new boolean[max + 1];
        int[] score = new int[max + 1];

        // 카드 존재 여부
        for (int x : cards) {
            exists[x] = true;
        }

        // 각 카드의 배수를 탐색하여 점수 계산
        for (int x : cards) {
            for (int multiple = x * 2; multiple <= max; multiple += x) {
                if (exists[multiple]) {
                    score[x]++;
                    score[multiple]--;
                }
            }
        }

        // 입력 순서대로
        StringBuilder sb = new StringBuilder();

        for (int x : cards) {
            sb.append(score[x]).append(' ');
        }

        System.out.println(sb);
    }

}