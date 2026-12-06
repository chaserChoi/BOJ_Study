import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());
        int M = Integer.parseInt(br.readLine());

        StringTokenizer st = new StringTokenizer(br.readLine());

        // 첫 번째 가로등 위치
        int first = Integer.parseInt(st.nextToken());

        // 시작점과 첫 번째 가로등 사이의 필요 높이
        int height = first;

        // 나머지 가로등의 위치 입력받으면서 처리
        for (int i = 1; i < M; i++) {
            int curr = Integer.parseInt(st.nextToken());

            int distance = curr - first;
            int requiredHeight = (distance + 1) / 2;

            height = Math.max(height, requiredHeight);

            // 현재 가로등을 이전 가로등으로 갱신
            first = curr;
        }

        // 마지막 가로등과 굴다리 끝점 사이 거리
        height = Math.max(height, N - first);

        System.out.println(height);
    }

}