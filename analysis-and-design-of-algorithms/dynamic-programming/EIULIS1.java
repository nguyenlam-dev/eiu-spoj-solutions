import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class EIULIS1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();

        int[] arr = new int[N];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        sc.close();

        List<Integer> tails = new ArrayList<>();

        for (Integer x : arr) {
            // return -(insert index - 1) if not found, return index of x if found.
            int position = Collections.binarySearch(tails, x);

            if (position < 0) {
                position = -(position + 1);
            }

            if (position == tails.size()) {
                tails.add(x);
            } else {
                tails.set(position, x);
            }
        }

        System.out.print(tails.size());
    }
}
