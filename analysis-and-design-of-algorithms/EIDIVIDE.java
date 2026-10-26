import java.util.Scanner;

public class EIDIVIDE {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        long number = scanner.nextLong();
        long left = scanner.nextLong();
        long right = scanner.nextLong();

        long countFromZeroToLeft = count(number, left - 1);
        long countFromZeroToRight = count(number, right);

        long countFromLeftToRight = countFromZeroToRight - countFromZeroToLeft;
        System.out.print(countFromLeftToRight);
    }

    static long count(long number, long mostRightIndex) {
        // midIndex > mostRightIndex (last condition):
        // new mostRightIndex = old mostRightIndex - midIndex (small - big = negative number)
        if (mostRightIndex < 0 || number == 0) {
            return 0;
        }

        long length = length(number);

        // mostRightIndex < midIndex (first condition)
        if (mostRightIndex == length) {
            return number;
        }

        long midIndex = length / 2 + 1;

        if (mostRightIndex < midIndex) {
            return count(number / 2, mostRightIndex);
        } else if (mostRightIndex == midIndex) {
            return number / 2 + number % 2;
        } else {
            return number / 2 + number % 2 + count(number / 2, mostRightIndex - midIndex);
        }
    }

    static long length(long number) {
        return number <= 1 ? 1 : 1 + 2 * length(number / 2);
    }
}
