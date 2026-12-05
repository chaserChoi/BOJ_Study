import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in));

        // 돌의 개수
        int N = Integer.parseInt(br.readLine());

        // 홀수 -> 상근이, 짝수 -> 창영이
        System.out.println(N % 2 == 1 ? "SK" : "CY");
    }

}