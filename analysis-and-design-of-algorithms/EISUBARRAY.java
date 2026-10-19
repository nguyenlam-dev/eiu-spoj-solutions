import java.util.Scanner;

public class EISUBARRAY {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int nElements = scanner.nextInt();
        int[] array = inputArray(nElements);

        int largestSum = maxSubarraySum(array);
        int smallestSum = Math.abs(minSubarraySum(array));

        System.out.print(Math.max(largestSum, smallestSum));
    }

    static int[] inputArray(int nElements) {
        int[] array = new int[nElements];
        for (int i = 0; i < array.length; i++) {
            array[i] = scanner.nextInt();
        }
        return array;
    }

    static int maxSubarraySum(int[] array) {
        int maxEndingHere = array[0];
        int maxSoFar = array[0];

        for (int i = 1; i < array.length; i++) {
            maxEndingHere = Math.max(array[i], maxEndingHere + array[i]);
            maxSoFar = Math.max(maxSoFar, maxEndingHere);
        }

        return maxSoFar;
    }

    static int minSubarraySum(int[] array) {
        int minEndingHere = array[0];
        int minSoFar = array[0];

        for (int i = 1; i < array.length; i++) {
            minEndingHere = Math.min(array[i], minEndingHere + array[i]);
            minSoFar = Math.min(minSoFar, minEndingHere);
        }

        return minSoFar;
    }
}
