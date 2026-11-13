import java.util.Arrays;
import java.util.Scanner;

// https://oj.eiu.edu.vn/problem/eistore
public class EIUSTORE {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int M = sc.nextInt();

        int[] prices = new int[N];
        for (int i = 0; i < prices.length; i++) {
            prices[i] = sc.nextInt();
        }

        sc.close();

        int[] minItems = new int[M + 1];
        Arrays.fill(minItems, M + 1);
        minItems[0] = 0;

        for (int money = 1; money <= M; money++) {
            for (int price : prices) {
                if (money >= price) {
                    minItems[money] = Math.min(minItems[money], minItems[money - price] + 1);
                }
            }
        }

        System.out.print(minItems[M]);
    }
}
