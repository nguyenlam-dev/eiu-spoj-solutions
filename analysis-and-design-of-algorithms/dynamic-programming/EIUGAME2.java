import java.util.Scanner;

// https://oj.eiu.edu.vn/problem/eiugame2
public class EIUGAME2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int r = sc.nextInt();
        int c = sc.nextInt();

        long[][] dp = new long[r + 1][c + 1];
        long[][] count = new long[r + 1][c + 1];

        for (int i = 1; i <= r; i++) {
            dp[i][0] = Long.MIN_VALUE;
        }

        for (int j = 1; j <= c; j++) {
            dp[0][j] = Long.MIN_VALUE;
        }

        dp[0][1] = 0;
        count[0][1] = 1;

        for (int i = 1; i <= r; i++) {
            for (int j = 1; j <= c; j++) {
                long number = sc.nextLong();
                // dp[i][j] is the best path with maximum value, after comparing cell above and
                // cell left.
                dp[i][j] = number + Math.max(dp[i - 1][j], dp[i][j - 1]);

                // If value of cell above and cell left are equal, then we can use one of two
                // paths.
                if (dp[i - 1][j] == dp[i][j - 1]) {
                    count[i][j] = (count[i - 1][j] + count[i][j - 1]) % 10_000_000L ;

                // If value of cell above or cell left is larger, then we take the path with higher value.
                } else if (dp[i - 1][j] < dp[i][j - 1]) {
                    count[i][j] = count[i][j - 1];
                } else {
                    count[i][j] = count[i - 1][j];
                }
            }
        }

        sc.close();

        System.out.print(dp[r][c] + " " + count[r][c]);
    }
}
