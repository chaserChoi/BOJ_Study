import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        int N = Integer.parseInt(br.readLine());
        String[] channels = new String[N];

        // 채널 리스트 입력
        for (int i = 0; i < N; i++) {
            channels[i] = br.readLine();
        }

        // 현재 화살표의 위치
        int pos = 0;

        // 1. 화살표를 KBS1의 위치까지 이동
        while (!channels[pos].equals("KBS1")) {
            pos++;
            sb.append('1');
        }

        // 2. KBS1을 첫 번째 위치까지 이동
        while (pos > 0) {
            swap(channels, pos, pos - 1);
            pos--;
            sb.append('4');
        }

        // 3. 화살표를 KBS2의 위치까지 이동
        while (!channels[pos].equals("KBS2")) {
            pos++;
            sb.append('1');
        }

        // 4. KBS2를 두 번째 위치까지 이동
        while (pos > 1) {
            swap(channels, pos, pos - 1);
            pos--;
            sb.append('4');
        }

        // 결과 출력
        System.out.println(sb);
    }

    // 두 채널의 위치를 교환하는 메서드
    private static void swap(String[] channels, int a, int b) {
        String temp = channels[a];
        channels[a] = channels[b];
        channels[b] = temp;
    }
}