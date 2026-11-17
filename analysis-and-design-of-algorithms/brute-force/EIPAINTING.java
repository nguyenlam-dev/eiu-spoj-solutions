import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class EIPAINTING {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int numberOfPaintings = scanner.nextInt();
        int[] paintings = inputArray(numberOfPaintings);
        int maxFrequency = findMaxFrequency(paintings);
        System.out.print(numberOfPaintings - maxFrequency);
    }

    public static int findMaxFrequency (int[] paintings) {
        Map<Integer, Integer> frequencies = new HashMap<>();

        for (int i = 0; i < paintings.length; i++) {
            frequencies.put(paintings[i], frequencies.getOrDefault(paintings[i], 0) + 1);
        }

        int maxFrequency = Integer.MIN_VALUE;
        for(Map.Entry<Integer, Integer> iterator : frequencies.entrySet()) {
            if (iterator.getValue() > maxFrequency) {
                maxFrequency = iterator.getValue();
            }
        }

        return maxFrequency;
    }

    public static int[] inputArray(int numberOfPaintings) {
        int[] paintings = new int[numberOfPaintings];
        for (int i = 0; i < paintings.length; i++) {
            paintings[i] = scanner.nextInt();
        }
        return paintings;
    }
}
