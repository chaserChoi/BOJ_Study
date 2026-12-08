import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());

        HashMap<String, Integer> map = new HashMap<>(); // 과일 종류별 누적 개수 저장

        for (int i = 0; i < N; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());

            String s = st.nextToken();
            int x = Integer.parseInt(st.nextToken());

            // 해당 과일 개수 누적
            map.put(s, map.getOrDefault(s, 0) + x);
        }

        // 개수가 정확히 5인 과일이 존재하는지 확인
        if (map.containsValue(5)) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }

}