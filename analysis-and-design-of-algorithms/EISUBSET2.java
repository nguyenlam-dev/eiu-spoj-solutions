import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class EISUBSET2 {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int numberOfElements = scanner.nextInt();
        int k = scanner.nextInt();
        List<Integer> numbers = readArray(numberOfElements);
        List<Integer> sums = new ArrayList<>();
        sums.add(0);

        int countSatisfied = 0;
        for (Integer number : numbers) {
            int oldSize = sums.size();
            for (int i = 0; i < oldSize; i++) {
                int oldSum = sums.get(i);
                int newSum = oldSum + number;

                if (newSum == k) {
                    countSatisfied++;
                }

                sums.add(newSum);
            }
        }

        System.out.print(countSatisfied);
    }

    public static List<Integer> readArray(int numberOfElements) {
        List<Integer> array = new ArrayList<>();
        for (int i = 0; i < numberOfElements; i++) {
            array.add(scanner.nextInt());
        }
        return array;
    }
}
