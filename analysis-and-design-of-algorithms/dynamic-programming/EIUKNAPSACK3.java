import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class EIUKNAPSACK3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int numberOfItems = scanner.nextInt();
        int maxWeightCapacity = scanner.nextInt();

        int[] weights = new int[numberOfItems + 1];
        int[] values = new int[numberOfItems + 1];

        for (int i = 1; i <= numberOfItems; i++) {
            weights[i] = scanner.nextInt();
            values[i] = scanner.nextInt();
        }

        scanner.close();

        long[][] dp = new long[numberOfItems + 1][maxWeightCapacity + 1];

        for (int i = 1; i <= numberOfItems; i++) {
            for (int j = 1; j <= maxWeightCapacity; j++) {
                if (j < weights[i]) {
                    dp[i][j] = dp[i - 1][j];
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i - 1][j - weights[i]] + values[i]);
                }
            }
        }

        System.out.println(dp[numberOfItems][maxWeightCapacity]);
        trace(numberOfItems, maxWeightCapacity, weights, values, dp);
    }

    static int printedCount = 0;
    static Deque<Integer> chosen = new ArrayDeque<>();

    public static void trace(int i, int j, int[] weights, int[] values, long[][] dp) {
        if (printedCount == 100) {
            return;
        }

        if (i == 0) {
            printChosenIndices();
            printedCount++;
            return;
        }

        if (j >= weights[i] && dp[i - 1][j - weights[i]] + values[i] == dp[i][j]) {
            chosen.push(i);
            trace(i - 1, j - weights[i], weights, values, dp);
            chosen.pop();
        }

        if (dp[i - 1][j] == dp[i][j]) {
            trace(i - 1, j, weights, values, dp);
        }
    }

    public static void printChosenIndices() {
        StringBuilder stringBuilder = new StringBuilder();
        for (Integer itemIndex : chosen) {
            if (stringBuilder.length() > 0) {
                stringBuilder.append(' ');
            }
            stringBuilder.append(itemIndex);
        }
        System.out.println(stringBuilder);
    }
}
