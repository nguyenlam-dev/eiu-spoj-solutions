import java.util.Scanner;

public class EIUHALF {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int[] values = new int[N];
        for (int i = 0; i < values.length; i++) {
            values[i] = sc.nextInt();
        }

        sc.close();

        int totalSum = 0;
        for (int value : values) {
            totalSum += value;
        }

        int half = totalSum / 2;

        // canMakeSum[i] is true if and only if some subset of the values sums exactly to i.
        boolean[] canMakeSum = new boolean[half + 1];
        canMakeSum[0] = true;

        // 0/1 knapsack: iterate i in descending order so that each value is used at most once.
        // After this loop, canMakeSum contains every achievable subset sum not exceeding half.
        for (int value : values) {
            for (int i = half; i >= value; i--) {
                if (canMakeSum[i - value]) {
                    canMakeSum[i] = true;
                }
            }
        }

        // Let M be the largest achievable sum not exceeding half. If group A has sum M,
        // group B has sum totalSum - M, so the difference is (totalSum - M) - M = totalSum - 2M.
        // Since M <= totalSum / 2, a larger M yields a smaller difference between the two groups.
        for (int M = half; M >= 0; M--) {
            if (canMakeSum[M]) {
                System.out.print(totalSum - 2 * M);
                return;
            }
        }
    }
}
