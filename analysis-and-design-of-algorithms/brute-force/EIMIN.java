import java.util.Arrays;
import java.util.Scanner;

public class EIMIN {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int numberOfElements = scanner.nextInt();
        int numberOfIterations = scanner.nextInt();

        int[] numbers = inputArray(numberOfElements);
        Arrays.sort(numbers);

        printMinimumDifferences(numberOfIterations, numbers);
    }

    static void printMinimumDifferences(int numberOfIterators, int[] numbers) {
        int startIndex = 0;
        int previous = 0;

        for (int i = 0; i < numberOfIterators; i++) {
            if (startIndex >= numbers.length) {
                System.out.println(0);
                continue;
            }

            int current = numbers[startIndex];
            System.out.println(current - previous);

            previous = current;

            while (startIndex < numbers.length && numbers[startIndex] == current) {
                startIndex++;
            }
        }
    }

    static int[] inputArray(int nElements) {
        int[] array = new int[nElements];
        for (int i = 0; i < array.length; i++) {
            array[i] = scanner.nextInt();
        }
        return array;
    }
}
