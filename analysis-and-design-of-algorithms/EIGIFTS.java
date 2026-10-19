import java.util.Arrays;
import java.util.Scanner;

public class EIGIFTS {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int numberOfItems = scanner.nextInt();
        int money = scanner.nextInt();
        int[] gifts = inputArray(numberOfItems);
        Arrays.sort(gifts);

        chooseGifts(money, gifts);

        if (maxSum == -1 && bestDiff == Integer.MAX_VALUE) {
            System.out.print("-1 -1");
        } else {
            System.out.print(maxSum + " " + bestDiff);
        }
    }

    static int maxSum = -1;
    static int bestDiff = Integer.MAX_VALUE;

    static void chooseGifts(int money, int[] gifts) {
        int left = 0;
        int right = gifts.length - 1;

        while (left < right) {
            int sum = gifts[left] + gifts[right];
            if (sum <= money) {
                int diff = Math.abs(gifts[left] - gifts[right]);

                if (sum > maxSum || (sum == maxSum && diff < bestDiff)) {
                    maxSum = sum;
                    bestDiff = diff;
                }

                left++;
            } else {
                right--;
            }
        }
    }

    static int[] inputArray(int numberOfElements) {
        int[] array = new int[numberOfElements];
        for (int i = 0; i < array.length; i++) {
            array[i] = scanner.nextInt();
        }
        return array;
    }
}
