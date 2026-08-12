import java.util.Scanner;

public class EIINPUR2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Read input values
        int N = scanner.nextInt();
        int X = scanner.nextInt();
        int M = scanner.nextInt();
        int K = scanner.nextInt();

        // Calculate and print the remaining payment
        System.out.println(calculateRemainingPayment(N, X, M, K));

        scanner.close();
    }

    public static int calculateRemainingPayment(int N, int X, int M, int K) {
        double low = 0.0;
        double high = 1.0; // Initial upper bound for interest rate (100%)
        double precision = 1e-5;

        // Binary search to find the interest rate
        while (high - low > precision) {
            double mid = (low + high) / 2;
            double balance = N;

            // Simulate M months of payments
            for (int month = 1; month <= M; month++) {
                balance = balance * (1 + mid) - X;
            }

            if (balance <= 0) {
                low = mid; // Interest rate is too high
            } else {
                high = mid; // Interest rate is too low
            }
        }

        // Now calculate the remaining balance after K months
        double interestRate = low;
        double remainingBalance = N;

        for (int month = 1; month <= K; month++) {
            remainingBalance = remainingBalance * (1 + interestRate) - X;
        }

        // Round to nearest integer
        return (int) Math.round(remainingBalance);
    }
}
