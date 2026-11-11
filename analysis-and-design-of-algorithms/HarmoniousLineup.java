import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class HarmoniousLineup {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.close();
        List<Integer> arr = beautifulArr(n);

        StringBuilder sb = new StringBuilder();
        for (Integer integer : arr) {
            sb.append(integer).append(" ");
        }

        System.out.print(sb.toString().trim());
    }

    static List<Integer> beautifulArr(int n) {
        if (n == 1) {
            List<Integer> result = new ArrayList<>();
            result.add(1);
            return result;
        }

        int oddSize = (n + 1) / 2;
        int evenSize = n / 2;

        List<Integer> left = beautifulArr(oddSize);
        List<Integer> right = beautifulArr(evenSize);

        List<Integer> odds = new ArrayList<>();
        List<Integer> evens = new ArrayList<>();

        for (Integer x : left) {
            odds.add(2 * x - 1);
        }

        for (Integer x : right) {
            evens.add(2 * x);
        }

        odds.addAll(evens);
        return odds;
    }
}
