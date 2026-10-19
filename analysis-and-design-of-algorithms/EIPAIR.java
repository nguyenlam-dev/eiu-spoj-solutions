import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class EIPAIR {
    static Scanner scanner = new Scanner(System.in);
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) {
        int numberOfTestCases = scanner.nextInt();
        doTestCase(numberOfTestCases);
        System.out.print(sb.toString().trim());
    }

    static void doTestCase(int numberOfTestCases) {
        for (int i = 0; i < numberOfTestCases; i++) {
            long totalPairs = 0;
            int numberOfGifts = scanner.nextInt();
            List<Integer> gifts = new ArrayList<>();

            for (int j = 0; j < numberOfGifts; j++) {
                gifts.add(scanner.nextInt());
            }

            Map<Integer, Integer> giftFrequencies = new HashMap<>();

            for (Integer gift : gifts) {
                giftFrequencies.put(gift, giftFrequencies.getOrDefault(gift, 0) + 1);
            }

            for (Map.Entry<Integer, Integer> entry : giftFrequencies.entrySet()) {
                long frequency = entry.getValue();

                if (frequency > 1) {
                    totalPairs += frequency * (frequency - 1) / 2;
                }
            }

            sb.append(totalPairs).append("\n");
        }
    }

    static long calculateExponent(int number) {
        long result = 1;
        for (int i = 1; i <= number; i++) {
            result *= i;
        }
        return result;
    }

    static int[] inputArray(int numberOfObjects) throws Exception {
        int[] array = new int[numberOfObjects];
        for (int i = 0; i < array.length; i++) {
            array[i] = scanner.nextInt();
        }
        return array;
    }
}
