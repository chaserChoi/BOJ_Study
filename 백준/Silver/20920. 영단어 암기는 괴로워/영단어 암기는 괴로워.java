import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken()); // 단어 개수
        int M = Integer.parseInt(st.nextToken()); // 최소 길이

        Map<String, Integer> wordCount = new HashMap<>(); // 단어별 등장 횟수 저장

        for (int i = 0; i < N; i++) {
            String word = br.readLine();

            // 길이가 M보다 짧은 단어는 제외
            if (word.length() < M) {
                continue;
            }

            // 단어 등장 횟수 증가
            wordCount.put(word, wordCount.getOrDefault(word, 0) + 1);
        }

        List<Map.Entry<String, Integer>> words = new ArrayList<>(wordCount.entrySet()); // 정렬 위해 HashMap의 Entry -> ArrayList에 저장

        // 우선순위에 따라 정렬
        words.sort((a, b) -> {
            // 1. 등장 횟수 내림차순
            int result = Integer.compare(b.getValue(), a.getValue());

            if (result != 0) {
                return result;
            }

            // 2. 단어 길이 내림차순
            result = Integer.compare(b.getKey().length(), a.getKey().length());

            if (result != 0) {
                return result;
            }

            // 3. 알파벳 사전 순 오름차순
            return a.getKey().compareTo(b.getKey());
        });

        // 정렬된 단어 출력
        for (Map.Entry<String, Integer> entry : words) {
            bw.write(entry.getKey());
            bw.newLine();
        }

        bw.flush();
    }
}