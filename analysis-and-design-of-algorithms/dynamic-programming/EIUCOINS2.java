import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class EIUCOINS2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();

        int[] arr = new int[N + 1];

        // arr = [0, 5, 1, 3, 2]
        for (int i = 1; i <= N; i++) {
            arr[i] = sc.nextInt();
        }

        sc.close();

        // dp = [0, 0, 0, 5, 5, 8, 8] -> maximum total value = 8
        long[] dp = new long[N + 3];
        for (int i = 3; i < dp.length; i++) {
            long skip = dp[i - 1];
            long take = dp[i - 2] + arr[i - 2];

            dp[i] = Math.max(take, skip);
        }

        List<Integer> indices = new ArrayList<>();
        int i = dp.length - 1;
        while (i >= 3) {
            if (dp[i] == dp[i - 1]) {
                i--;
            } else {
                // Add index i - 2 to match with index of array, not dp.
                indices.add(i - 2);
                i -= 2;
            }
        }

        System.out.println(dp[dp.length - 1]);
        for (int j = indices.size() - 1; j >= 0; j--) {
            System.out.print(indices.get(j)+ " ");
        }
    }
}
