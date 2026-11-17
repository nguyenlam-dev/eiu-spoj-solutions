import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class EIUSUBSET1 {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int numberOfElements = scanner.nextInt();
        List<List<Integer>> subSets = new ArrayList<>();

        subSets.add(new ArrayList<>());

        List<Integer> numbers = readArray(numberOfElements);

        for (int i = numbers.size() - 1; i >= 0; i--) {
            int oldSize = subSets.size();
            for (int j = 0; j < oldSize; j++) {
                List<Integer> newSubSet = new ArrayList<>(subSets.get(j));
                newSubSet.add(numbers.get(i));
                subSets.add(newSubSet);
            }
        }

        System.out.println(subSets.size() - 1);

        // No print empty subset, so start with 1
        for (int i = 1; i < subSets.size(); i++) {
            List<Integer> subSet = subSets.get(i);
            for (int j = subSet.size() - 1; j >= 0; j--) {
                System.out.print(subSet.get(j) + " ");
            }
            System.out.println();
        }
    }

    public static List<Integer> readArray(int numberOfElements) {
        List<Integer> array = new ArrayList<>();
        for (int i = 0; i < numberOfElements; i++) {
            array.add(scanner.nextInt());
        }
        return array;
    }
}
