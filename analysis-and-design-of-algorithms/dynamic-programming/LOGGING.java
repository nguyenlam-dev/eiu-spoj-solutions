import java.util.Scanner;

// https://oj.eiu.edu.vn/problem/logging
public class LOGGING {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int[] arr = new int[n];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        sc.close();

        long res = calcMaxMoney(arr);

        System.out.print(res);
    }

    static long calcMaxMoney(int[] arr) {
        long[] dp = new long[arr.length + 2];

        for (int i = 2; i < dp.length; i++) {
            long take = dp[i - 1];
            long skip = dp[i - 2] + arr[i - 2];

            if (take < skip) {
                dp[i] = skip;
            } else {
                dp[i] = take;
            }
        }

        return dp[dp.length - 1];
    }
}
