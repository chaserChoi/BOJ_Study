import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());
        int[][] arr = new int[n][2];
        
        // 구간의 시작점 & 끝점 설정
        for (int i = 0; i < n; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());

            int h = Integer.parseInt(st.nextToken());
            int o = Integer.parseInt(st.nextToken());
            
            arr[i][0] = Math.min(h, o);
            arr[i][1] = Math.max(h, o);
        }

        int d = Integer.parseInt(br.readLine());
        
        // 구간의 끝점을 기준으로 오름차순 정렬
        Arrays.sort(arr, (a, b) -> Integer.compare(a[1], b[1]));
        
        // 구간의 시작점을 저장하는 최소 힙
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        int answer = 0;

        // 각 구간의 끝점을 기준으로 스위핑
        for (int[] interval : arr) {
            int start = interval[0];
            int end = interval[1];

            // 철로보다 긴 구간은 제외
            if (end - start > d) {
                continue;
            }

            // 현재 구간의 시작점 삽입
            pq.offer(start);

            // 현재 철로의 왼쪽 끝
            int left = end - d;

            // 철로의 범위를 벗어나는 구간 제거
            while (!pq.isEmpty() && pq.peek() < left) {
                pq.poll();
            }

            // 최대 인원 갱신
            answer = Math.max(answer, pq.size());
        }

        System.out.println(answer);
    }

}