import java.util.Scanner;

public class EIUDC1 {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int numberOfElements = scanner.nextInt();
        int[] numbers = readArray(numberOfElements);
        long result = divideConquer(0, numbers.length - 1, numbers);
        System.out.print(result);
    }

    static long divideConquer(int left, int right, int[] numbers) {
        if (left == right) {
            return numbers[left];
        }

        int mid = left + (right - left) / 2;

        long leftVal = divideConquer(left, mid, numbers);
        long rightVal = divideConquer(mid + 1, right, numbers);

        return leftVal - rightVal;
    }

    static int[] readArray(int numberOfElements) {
        int[] array = new int[numberOfElements];
        for (int i = 0; i < array.length; i++) {
            array[i] = scanner.nextInt();
        }
        return array;
    }
}
