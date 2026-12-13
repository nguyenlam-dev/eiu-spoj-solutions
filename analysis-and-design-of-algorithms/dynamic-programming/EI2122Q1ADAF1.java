import java.util.Scanner;

public class EI2122Q1ADAF1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int numberOfCells = scanner.nextInt();

        long totalSum = 0;
        int[] cellValues = new int[numberOfCells + 1];

        for (int i = 1; i < cellValues.length; i++) {
            int number = scanner.nextInt();
            cellValues[i] = number;
            totalSum += number;
        }

        scanner.close();

        long[] dp = new long[numberOfCells + 1];
        dp[1] = Math.max(dp[1], cellValues[1]);

        for (int i = 2; i <= numberOfCells; i++) {
            dp[i] = Math.max(dp[i - 1], dp[i - 2] + cellValues[i]);
        }

        System.out.print(dp[numberOfCells] + totalSum);
    }
}
