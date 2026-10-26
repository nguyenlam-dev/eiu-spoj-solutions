import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class EIEQUALS {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int numberOfIntegers = scanner.nextInt();
        int k = scanner.nextInt();

        int[] firstArray = inputArray(numberOfIntegers);
        int[] secondArray = inputArray(numberOfIntegers);

        Arrays.sort(firstArray);
        Arrays.sort(secondArray);

        List<Integer> tempA = new ArrayList<>();
        List<Integer> tempB = new ArrayList<>();

        int i = 0;
        int j = 0;
        while(i < firstArray.length && j < secondArray.length) {
            if (firstArray[i] == secondArray[j]) {
                i++;
                j++;
            } else if (firstArray[i] > secondArray[j]) {
                tempB.add(secondArray[j]);
                j++;
            } else {
                tempA.add(firstArray[i]);
                i++;
            }
        }

        while(i < firstArray.length) {
            tempA.add(firstArray[i++]);
        }

        while(j < secondArray.length) {
            tempB.add(secondArray[j++]);
        }

        if (tempA.size() > 1 || tempB.size() > 1) {
            System.out.print("NO");
            return;
        }

        if (tempA.size() == 0 && tempB.size() == 0) {
            System.out.print("YES");
            return;
        }

        if (Math.abs(tempA.get(0) - tempB.get(0)) <= k) {
            System.out.print("YES");
        } else {
            System.out.print("NO");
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
