import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        // 신청 횟수 & 게임 종류
        int N = Integer.parseInt(st.nextToken());
        char game = st.nextToken().charAt(0);

        // 중복 신청자를 제거하기 위한 Hash
        HashSet<String> players = new HashSet<>();

        for (int i = 0; i < N; i++) {
            players.add(br.readLine());
        }

        // 임스를 제외한 게임별 필요 인원수
        int required = 0;

        switch (game) {
            case 'Y':
                required = 1;
                break;
            case 'F':
                required = 2;
                break;
            case 'O':
                required = 3;
                break;
        }

        // 최대 게임 횟수
        int result = players.size() / required;

        System.out.println(result);
    }

}