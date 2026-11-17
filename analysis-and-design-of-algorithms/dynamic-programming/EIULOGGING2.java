import java.util.Scanner;

// https://oj.eiu.edu.vn/problem/eiulogging2
public class EIULOGGING2 {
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
        long[] dp = new long[arr.length + 3];

        for (int i = 3; i < dp.length; i++) {
            long skip = dp[i - 1];
            long take = dp[i - 3] + arr[i - 3];

            if (skip < take) {
                dp[i] = take;
            } else {
                dp[i] = skip;
            }
        }

        return dp[dp.length - 1];
    }
}
