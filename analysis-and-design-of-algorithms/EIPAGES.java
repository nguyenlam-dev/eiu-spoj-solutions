import java.util.Arrays;
import java.util.Scanner;

public class EIPAGES {
    static Scanner scanner = new Scanner(System.in);
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) {
        int numberOfPages = scanner.nextInt();
        int[] pageNumbers = inputArray(numberOfPages);
        Arrays.sort(pageNumbers);
        buildOrderedPages(pageNumbers);
        System.out.print(sb.toString().trim());
    }

    static void buildOrderedPages(int[] pageNumbers) {
        int start = 0;
        int end = 0;

        while (start < pageNumbers.length) {
            end = start + 1;

            while (end < pageNumbers.length) {
                if (pageNumbers[end] - pageNumbers[start] != end - start) {
                    break;
                }
                end++;
            }

            if (end - start >= 3) {
                sb.append(pageNumbers[start]).append("-").append(pageNumbers[end - 1]).append(" ");
            } else {
                for (int i = start; i < end; i++) {
                    sb.append(pageNumbers[i]).append(" ");
                }
            }

            start = end;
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
