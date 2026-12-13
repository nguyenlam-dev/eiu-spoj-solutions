import java.util.Scanner;

public class EI2122Q3ADAF3 {
    static final long MOD = 1_000_000_007L;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();

        scanner.close();

        int totalSum = n * (n + 1) / 2;

        if (totalSum % 2 != 0) {
            System.out.print(0);
            return;
        }

        int target = totalSum / 2;
        long[] waysToReachSum = new long[target - n + 1];
        waysToReachSum[0] = 1;

        for (int i = 1; i <= n - 1; i++) {
            for (int currentSum = target - n; currentSum >= i; currentSum--) {
                waysToReachSum[currentSum] = (waysToReachSum[currentSum - i] + waysToReachSum[currentSum]) % MOD;
            }
        }

        System.out.print(waysToReachSum[target - n]);
    }
}
