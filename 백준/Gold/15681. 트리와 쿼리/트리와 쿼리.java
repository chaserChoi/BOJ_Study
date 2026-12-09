import java.io.*;
import java.util.*;

public class Main {

    static int N, R, Q;

    static List<List<Integer>> graph;

    static int[] parent;
    static int[] size;
    static int[] order;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        R = Integer.parseInt(st.nextToken());
        Q = Integer.parseInt(st.nextToken());

        // 인접 리스트
        graph = new ArrayList<>();

        for (int i = 0; i <= N; i++) {
            graph.add(new ArrayList<>());
        }

        parent = new int[N + 1];
        size = new int[N + 1];
        order = new int[N];

        // 자기 자신 포함 => 1 초기화
        Arrays.fill(size, 1);

        // 무방향 간선
        for (int i = 0; i < N - 1; i++) {
            st = new StringTokenizer(br.readLine());

            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());

            graph.get(u).add(v);
            graph.get(v).add(u);
        }

        // 모든 정점의 서브트리 크기 계산
        dfs(R);

        // 쿼리
        for (int i = 0; i < Q; i++) {
            int u = Integer.parseInt(br.readLine());

            bw.write(String.valueOf(size[u]));
            bw.newLine();
        }

        bw.flush();
        bw.close();
        br.close();

    }

    private static void dfs(int root) {
        // DFS 사용할 스택
        int[] stack = new int[N];

        int top = 0;
        int idx = 0;

        stack[top++] = root;
        parent[root] = 0;

        // 1. DFS 수행하여 부모와 방문 순서 기록
        while (top > 0) {
            int current = stack[--top];
            order[idx++] = current;

            for (int next : graph.get(current)) {
                // 부모 정점으로 되돌아가지 않도록 처리
                if (next == parent[current]) {
                    continue;
                }

                parent[next] = current;
                stack[top++] = next;
            }
        }

        // 2. 방문 순서 역순 탐색
        for (int i = idx - 1; i >= 0; i--) {
            int current = order[i];
            int p = parent[current];

            // 루트가 아니라면 부모에게 크기 누적
            if (p != 0) {
                size[p] += size[current];
            }
        }
    }

}