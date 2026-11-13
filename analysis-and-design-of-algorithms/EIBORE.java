import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

// https://oj.eiu.edu.vn/problem/eibore
public class EIBORE {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        // Maps each distinct value in the input to the sum of all its occurrences.
        // This sum equals the total score obtained by selecting every element
        // equal to that value.
        Map<Integer, Long> map = new HashMap<>();
        for (int i = 0; i < n; i++) {
            int num = sc.nextInt();
            map.put(num, map.getOrDefault(num, 0L) + num);
        }
        sc.close();

        // Collect the distinct values and sort them in ascending order.
        List<Integer> arr = new ArrayList<>(map.keySet());
        arr.sort((n1, n2) -> Integer.compare(n1, n2));

        // The maximum value present in the input.
        int max = arr.get(arr.size() - 1);

        // dp[i] denotes the maximum score attainable using only values in [1, i].
        // Selecting value i forbids selecting value i - 1, which yields the recurrence:
        //     dp[i] = max(dp[i - 1], dp[i - 2] + sum(i))
        long[] dp = new long[max + 1];
        dp[0] = 0;
        dp[1] = map.getOrDefault(1, 0L);

        for (int i = 2; i <= max; i++) {
            dp[i] = Math.max(dp[i - 1], dp[i - 2] + map.getOrDefault(i, 0L));
        }

        System.out.print(dp[max]);
    }
}
