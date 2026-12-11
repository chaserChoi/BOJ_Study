import java.io.*;
import java.util.*;

public class Main {

    static int[] parent;
    static int[] size;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        // 서로소 집합
        makeSet(n);

        // 입력 순서대로 간선 처리
        for (int i = 1; i <= m; i++) {
            st = new StringTokenizer(br.readLine());

            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());

            // 합치기 실패하면 사이클 발생
            if (!union(a, b)) {
                System.out.println(i);
                return;
            }
        }

        System.out.println(0);// 모든 차례에서 사이클 발생 X
    }

    // 서로소 집합 초기화
    private static void makeSet(int n) {
        parent = new int[n];
        size = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }
    }

    // 두 집합 합치기 (크기 기반)
    private static boolean union(int a, int b) {
        int rootA = find(a);
        int rootB = find(b);

        // 이미 같은 집합이라면 => 사이클 발생
        if (rootA == rootB) {
            return false;
        }

        // 작은 집합을 큰 집합에 연결
        if (size[rootA] < size[rootB]) {
            int temp = rootA;
            rootA = rootB;
            rootB = temp;
        }

        parent[rootB] = rootA;
        size[rootA] += size[rootB];

        return true;
    }

    // 집합의 대표 원소 탐색 (경로 압축)
    private static int find(int a) {
        if (parent[a] == a) {
            return a;
        }

        return parent[a] = find(parent[a]);
    }
}