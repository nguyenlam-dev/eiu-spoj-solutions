import java.util.Scanner;
import java.util.Arrays;

class EIEVERYN {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        var T = sc.nextInt();

        for (var t = 1; t <= T; t++) {
            int n = sc.nextInt(), m = sc.nextInt();

            boolean[] flags = new boolean[m + 1];
            Arrays.fill(flags, false);

            for (var i = 0; i < n; i++) {
                var num = sc.nextInt();
                if (1 <= num && num <= m) {
                    flags[num] = true;
                }
            }

            var i = 1;
            for (i = 1; i <= m; i++)
                if (!flags[i])
                    break;
            System.out.println(i == m + 1 ? "Yes" : "No");
        }
        sc.close();
    }
}
