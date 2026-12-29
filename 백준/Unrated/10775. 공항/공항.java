import java.io.*;
import java.util.*;

public class Main {

    static int[] parent;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int G = Integer.parseInt(br.readLine());
        int P = Integer.parseInt(br.readLine());

        parent = new int[G + 1];

        // 분리 집합
        for (int i = 0; i <= G; i++) {
            parent[i] = i;
        }

        int count = 0;

        for (int i = 0; i < P; i++) {
            int g = Integer.parseInt(br.readLine());

            int gate = find(g); // 도킹 가능한 가장 큰 게이트

            // 도킹할 수 없으면 공항 폐쇄
            if (gate == 0) {
                break;
            }

            // 사용한 게이트 제거
            union(gate, gate - 1);

            count++;
        }

        System.out.println(count);
    }

    // x 이하에서 가장 큰 사용 가능한 게이트 탐색
    // 반복문 이용한 경로 압축
    private static int find(int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }

    // 사용한 게이트 -> 이전 빈 게이트와 연결
    private static void union(int a, int b) {
        a = find(a);
        b = find(b);

        parent[a] = b;
    }
}