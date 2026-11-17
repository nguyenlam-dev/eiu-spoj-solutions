import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class EI2122Q1ADAM1 {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int nElements = scanner.nextInt();
        int x = scanner.nextInt();
        int[] array = inputArray(nElements);
        System.out.print(countPairs(array, x));
    }

    static int[] inputArray(int nElements) {
        int[] array = new int[nElements];
        for (int i = 0; i < array.length; i++) {
            array[i] = scanner.nextInt();
        }
        return array;
    }

    static int countPairs(int[] array, int x) {
        int counter = 0;
        Map<Integer, Integer> frequencies = new HashMap<>();
        for (int i = 0; i < array.length; i++) {
            int b = array[i];
            int a = b - x;
            if (frequencies.containsKey(a)) {
                counter += frequencies.get(a);
            }
            frequencies.put(array[i], frequencies.getOrDefault(array[i], 0) + 1);
        }

        return counter;
    }
}
