import java.util.Scanner;

/**
 * EIUKNAPSACK2
 */
public class EIUKNAPSACK2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int W = sc.nextInt();

        int[] weights = new int[N + 1];
        int[] values = new int[N + 1];

        for (int i = 1; i <= N; i++) {
            weights[i] = sc.nextInt();
            values[i] = sc.nextInt();
        }

        sc.close();

        long[][] dp = new long[N + 1][W + 1];
        for (int i = 1; i <= N; i++) {
            for (int j = 1; j <= W; j++) {
                if (j < weights[i]) {
                    dp[i][j] = dp[i - 1][j];
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i - 1][j - weights[i]] + values[i]);
                }
            }
        }

        System.out.println(dp[N][W]);

        int remainingCapacity = W;
        for (int item = N; item >= 1; item--) {
            if (dp[item][remainingCapacity] != dp[item - 1][remainingCapacity]) {
                System.out.print(item + " ");
                remainingCapacity -= weights[item];
            }
        }
    }
}
