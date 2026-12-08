import java.io.*;
import java.util.*;

public class Main {

    static int count;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        int T = Integer.parseInt(br.readLine());

        for (int i = 0; i < T; i++) {
            String s = br.readLine();

            // 테스트케이스마다 호출 횟수 초기화
            count = 0;

            int result = isPalindrome(s);

            sb.append(result).append(" ").append(count).append("\n");
        }

        System.out.println(sb);
    }

    public static int recursion(String s, int l, int r) {
        // 재귀 함수 호출 횟수 증가
        count++;

        // 모든 문자 비교 끝난 경우
        if (l >= r) {
            return 1;
        }

        // 양쪽 문자가 서로 다른 경우
        if (s.charAt(l) != s.charAt(r)) {
            return 0;
        }

        // 양쪽 문자가 같으면 안쪽으로 이동
        return recursion(s, l + 1, r - 1);
    }

    public static int isPalindrome(String s) {
        return recursion(s, 0, s.length() - 1);
    }
}