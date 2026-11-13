import java.util.Scanner;

public class EICOL {
    // https://oj.eiu.edu.vn/problem/eiucol
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int p1 = sc.nextInt();
        int p2 = sc.nextInt();
        int p3 = sc.nextInt();

        sc.close();

        int waysWithTwoFoods[] = new int[x + 1];
        for (int money = 0; money < waysWithTwoFoods.length; money++) {
            waysWithTwoFoods[money] = 0;

            if (money % p1 == 0) {
                waysWithTwoFoods[money] += 1;   
            }

            if (money >= p2) {
                waysWithTwoFoods[money] += waysWithTwoFoods[money - p2];
            }
        }

        long totalWays = 0;
        int remainingMoney = x;
        while (remainingMoney >= 0) {
            totalWays = totalWays + waysWithTwoFoods[remainingMoney];
            remainingMoney -= p3;
        }

        System.out.print(totalWays);
    }
}
