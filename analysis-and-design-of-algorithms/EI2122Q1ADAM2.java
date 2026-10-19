import java.util.Arrays;
import java.util.Scanner;

public class EI2122Q1ADAM2 {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int nMen = scanner.nextInt();
        int nWomen = scanner.nextInt();
        int xPairs = scanner.nextInt();

        int[] manHeights = inputArray(nMen);
        int[] womanHeights = inputArray(nWomen);

        Arrays.sort(manHeights);
        Arrays.sort(womanHeights);

        int result = binarySearch(xPairs, manHeights, womanHeights);
        System.out.print(result);
    }

    static int binarySearch(int xPairs, int[] manHeights, int[] womanHeights) {
        int start = 0;
        int end = Integer.MAX_VALUE;
        int result = 0;

        while (start <= end) {
            /*
             * Avoid overflow.
             * Explain:
             * Old formula: (start + end) / 2
             *
             * In first iteration:
             * mid = (0 + 2,147,483,647) / 2
             *
             * In second iteration:
             * if start = mid + 1 in 1st loop, then start = 1,073,741,823.
             * mid = (1,073,741,823 + 2,147,483,647) / 2
             * (1,073,741,823 + 2,147,483,647) exceeds Integer.MAX_VALUE, causing overflow.
             *
             * New formula: mid = start + (end - start) / 2
             *
             * In second iteration
             * 1,073,741,823 + (2,147,483,647 - 1,073,741,823) / 2,
             *
             * Calculate half distance between start and end:
             * (2,147,483,647 - 1,073,741,823) does not exceed Integer.MAX_VALUE, so not
             * causing overflow.
             */
            int mid = start + (end - start) / 2;

            if (isFormXPairs(mid, xPairs, manHeights, womanHeights)) {
                result = mid;
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }

        return result;
    }

    static boolean isFormXPairs(int height, int xPairs, int[] manHeights, int[] womanHeights) {
        int manIndex = 0;
        int womanIndex = 0;
        int pairCounter = 0;

        while (manIndex < manHeights.length && womanIndex < womanHeights.length) {
            int diff = Math.abs(manHeights[manIndex] - womanHeights[womanIndex]);
            if (diff <= height) {
                manIndex++;
                womanIndex++;
                pairCounter++;

                if (pairCounter >= xPairs) {
                    return true;
                }
            } else if (manHeights[manIndex] + height < womanHeights[womanIndex]) {
                manIndex++;
            } else {
                womanIndex++;
            }
        }

        return false;
    }

    static int[] inputArray(int nElements) {
        int[] array = new int[nElements];
        for (int i = 0; i < array.length; i++) {
            array[i] = scanner.nextInt();
        }
        return array;
    }
}
