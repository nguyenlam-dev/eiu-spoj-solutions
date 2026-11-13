import java.util.Scanner;

// https://oj.eiu.edu.vn/problem/eithief2/
public class EITHIEF2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int W = sc.nextInt();

        int[] weights = new int[n + 1];
        long[] vals = new long[n + 1];

        for (int i = 1; i <= n; i++) {
            weights[i] = sc.nextInt();
            vals[i] = sc.nextLong();
        }

        sc.close();

        long[][] V = new long[n + 1][W + 1];
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= W; j++) {
                if (j < weights[i]) {
                    // Item i is too heavy for current capacity j -> must skip it.
                    V[i][j] = V[i - 1][j];

                } else {
                    // Item i fits in current capacity j -> compare skipping vs. taking item i:
                    // - skip: keep best value from previous i-1 items at capacity j.
                    // - take: value of item i + best value from previous i-1 items in remaining
                    // capacity (j - weights[i]).
                    long skip = V[i - 1][j];
                    long take = vals[i] + V[i - 1][j - weights[i]];
                    V[i][j] = Math.max(skip, take);
                }
            }
        }

        System.out.print(V[n][W]);
    }
}
