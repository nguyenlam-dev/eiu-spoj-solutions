import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class EIULIS2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();

        int[] arr = new int[N + 1];
        for (int i = 1; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        sc.close();

        int[] prev = new int[N + 1]; // 0 = no predecessor (array is 1-based)
        List<Integer> tails = new ArrayList<>();
        List<Integer> tailIndex = new ArrayList<>();

        for (int i = 1; i <= N; i++) {
            int pos = Collections.binarySearch(tails, arr[i]);
            if (pos < 0)
                pos = -(pos + 1);

            if (pos == tails.size()) {
                tails.add(arr[i]);
                tailIndex.add(i);
            } else {
                tails.set(pos, arr[i]);
                tailIndex.set(pos, i);
            }
            prev[i] = (pos == 0) ? 0 : tailIndex.get(pos - 1);
        }

        System.out.println(tails.size());
        StringBuilder sb = new StringBuilder();
        if (!tailIndex.isEmpty()) {
            for (int cur = tailIndex.get(tailIndex.size() - 1); cur != 0; cur = prev[cur]) {
                sb.append(cur).append(' ');
            }
        }
        System.out.print(sb.toString().trim());
    }
}
