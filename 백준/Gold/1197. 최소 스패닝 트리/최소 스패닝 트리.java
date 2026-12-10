import java.io.*;
import java.util.*;

public class Main {

    static int[] parent;
    static int[] size;

    // 간선 정보 클래스
    static class Edge implements Comparable<Edge> {
        int from;
        int to;
        int weight;

        public Edge(int from, int to, int weight) {
            this.from = from;
            this.to = to;
            this.weight = weight;
        }

        // 가중치 기준 오름차순 정렬
        @Override
        public int compareTo(Edge o) {
            return Integer.compare(this.weight, o.weight);
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int V = Integer.parseInt(st.nextToken());
        int E = Integer.parseInt(st.nextToken());

        parent = new int[V + 1];
        size = new int[V + 1];

        // 유니온 파인드
        for (int i = 1; i <= V; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        Edge[] edges = new Edge[E];

        // 간선 정보
        for (int i = 0; i < E; i++) {
            st = new StringTokenizer(br.readLine());

            int A = Integer.parseInt(st.nextToken());
            int B = Integer.parseInt(st.nextToken());
            int C = Integer.parseInt(st.nextToken());

            edges[i] = new Edge(A, B, C);
        }

        // 가중치 기준 오름차순 정렬
        Arrays.sort(edges);

        long result = 0L;
        int count = 0;

        // 크루스칼 알고리즘
        for (Edge edge : edges) {
            // 최소 스패닝 트리 완성
            if (count == V - 1) {
                break;
            }

            // 사이클 발생하지 않은 경우
            if (union(edge.from, edge.to)) {
                result += edge.weight;
                count++;
            }
        }

        System.out.println(result);
    }

    // 두 집합 합치기
    private static boolean union(int a, int b) {
        int rootA = find(a);
        int rootB = find(b);

        // 같은 집합이면 => 사이클 발생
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

    // 대표 정점 탐색 (경로 압축)
    private static int find(int x) {
        if (parent[x] == x) {
            return x;
        }

        return parent[x] = find(parent[x]);
    }

}