import java.util.Scanner;

// https://oj.eiu.edu.vn/problem/eiugame
public class EIUGAME {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int r = sc.nextInt();
        int c = sc.nextInt();

        long[][] dp = new long[r + 1][c + 1];
        for (int i = 0; i <= r; i++) {
            dp[i][0] = Long.MIN_VALUE;
        }

        for (int j = 0; j <= c; j++) {
            dp[0][j] = Long.MIN_VALUE;
        }

        dp[0][1] = 0;

        for (int i = 1; i <= r; i++) {
            for (int j = 1; j <= c; j++) {
                int number = sc.nextInt();
                dp[i][j] = number + Math.max(dp[i - 1][j], dp[i][j - 1]);
            }
        }

        sc.close();
        System.out.print(dp[r][c]);
    }
}
