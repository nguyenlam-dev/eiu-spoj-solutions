import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class EIUCOINS3 {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int numberOfCoins = scanner.nextInt();
        int[] coinValues = inputArray(numberOfCoins);

        long[] dp = new long[numberOfCoins + 1];
        dp[1] = coinValues[1];

        for (int i = 2; i <= numberOfCoins; i++) {
            dp[i] = Math.max(dp[i - 1], dp[i - 2] + coinValues[i]);
        }

        System.out.println(dp[numberOfCoins]);

        find(numberOfCoins, dp, coinValues);
    }

    public static int[] inputArray(int n) {
        int[] array = new int[n + 1];
        for (int i = 1; i < array.length; i++) {
            array[i] = scanner.nextInt();
        }
        return array;
    }

    static int printedCount = 0;
    static Deque<Integer> chosen = new ArrayDeque<>();

    public static void find(int i, long[] dp, int[] coinValues) {
        if (printedCount == 100) {
            return;
        }

        if (i <= 0) {
            printIndices();
            printedCount++;
            return;
        }

        long takeValue = 0;
        if (i >= 2) {
            takeValue = dp[i - 2] + coinValues[i];
        } else {
            takeValue = coinValues[i];
        }

        if (dp[i] == takeValue) {
            chosen.push(i);
            find(i - 2, dp, coinValues);
            chosen.pop();
        }

        if (dp[i] == dp[i - 1]) {
            find(i - 1, dp, coinValues);
        }
    }

    public static void printIndices() {
        StringBuilder line = new StringBuilder();
        for (int coinIndex : chosen) {
            if (line.length() > 0) {
                line.append(' ');
            }
            line.append(coinIndex);
        }
        System.out.println(line);
    }
}
