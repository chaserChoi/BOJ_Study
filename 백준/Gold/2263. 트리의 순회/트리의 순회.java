import java.io.*;
import java.util.*;

public class Main {

    static int n;
    static int[] inorder;
    static int[] postorder;
    static int[] position;

    static StringBuilder sb = new StringBuilder();

    // 각 서브트리 탐색 범위
    static class Range {
        int inStart, inEnd, postStart, postEnd;

        Range(int inStart, int inEnd, int postStart, int postEnd) {
            this.inStart = inStart;
            this.inEnd = inEnd;
            this.postStart = postStart;
            this.postEnd = postEnd;
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        n = Integer.parseInt(br.readLine());

        inorder = new int[n];
        postorder = new int[n];
        position = new int[n + 1];

        // 인오더 입력 및 정점별 인덱스 저장
        StringTokenizer st = new StringTokenizer(br.readLine());

        for (int i = 0; i < n; i++) {
            inorder[i] = Integer.parseInt(st.nextToken());
            position[inorder[i]] = i;
        }

        // 포스트오더 입력
        st = new StringTokenizer(br.readLine());;

        for (int i = 0; i < n; i++) {
            postorder[i] = Integer.parseInt(st.nextToken());
        }

        // 프리오더 탐색
        preorder();

        System.out.println(sb);
    }

    private static void preorder() {
        Deque<Range> stack = new ArrayDeque<>();

        // 전체 트리 탐색 범위 삽입
        stack.push(new Range(0, n - 1, 0, n - 1));

        while (!stack.isEmpty()) {
            Range curr = stack.pop();

            int inStart = curr.inStart;
            int inEnd = curr.inEnd;
            int postStart = curr.postStart;
            int postEnd = curr.postEnd;

            // 포스트오더의 마지막 원소가 루트
            int root = postorder[postEnd];

            // 프리오더는 루트를 먼저 출력
            sb.append(root).append(' ');

            // 인오더에서 루트 위치 확인
            int rootIndex = position[root];

            // 왼쪽 서브트리 크기
            int leftSize = rootIndex - inStart;

            // 오른쪽 서브트리를 먼저 삽입
            if (rootIndex < inEnd) {
                stack.push(new Range(rootIndex + 1, inEnd, postStart + leftSize, postEnd - 1));
            }

            // 왼쪽 서브트리 나중에 삽입
            if (inStart < rootIndex) {
                stack.push(new Range(inStart, rootIndex - 1, postStart, postStart + leftSize - 1));
            }
        }
    }

}