import java.util.Scanner;

public class EICELGAME {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];

        long base = 0;
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
            base += arr[i];
        }
        sc.close();

        long[] dp = new long[n + 2];
        for (int i = 2; i < dp.length; i++) {
            long take = dp[i - 1];
            long skip = dp[i - 2] + arr[i - 2];

            dp[i] = Math.max(take, skip);
        }

        System.out.print(dp[dp.length - 1] + base);
    }
}
