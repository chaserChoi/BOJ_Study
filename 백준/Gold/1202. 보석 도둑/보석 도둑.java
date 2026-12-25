import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());

        int[][] jewels = new int[N][2];
        int[] bags = new int[K];

        // 보석 정보
        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());

            jewels[i][0] = Integer.parseInt(st.nextToken());
            jewels[i][1] = Integer.parseInt(st.nextToken());
        }

        // 가방 정보
        for (int i = 0; i < K; i++) {
            bags[i] = Integer.parseInt(br.readLine());
        }

        // 보석을 무게 기준으로 오름차순 정렬
        Arrays.sort(jewels, (a, b) ->
                Integer.compare(a[0], b[0]));

        // 가방을 최대 허용 무게 기준으로 오름차순 정렬
        Arrays.sort(bags);

        // 보석의 가격 저장하는 최대 힙
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());

        long answer = 0L;
        int idx = 0;

        // 작은 가방부터 순차적으로 탐색
        for (int i = 0; i < K; i++) {
            // 현재 가방에 담을 수 있는 보석을 모두 삽입
            while (idx < N && jewels[idx][0] <= bags[i]) {
                pq.offer(jewels[idx][1]);
                idx++;
            }

            // 가장 가격이 비싼 보석 선택
            if (!pq.isEmpty()) {
                answer += pq.poll();
            }
        }

        System.out.println(answer);
    }

}