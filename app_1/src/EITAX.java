import java.util.Scanner;

class EITAX {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        long salary = sc.nextLong();
        sc.close();
        long remainSalary = salary - 9_000_000;
        double taxPay = 0;

        long[] moneyLevels = new long[] { 0, 5_000_000, 10_000_000, 18_000_000, 32_000_000, 52_000_000, 80_000_000,
                Long.MAX_VALUE };
        double[] taxRate = new double[] { 0.05, 0.1, 0.15, 0.2, 0.25, 0.3, 0.35 };

        for (int level = 0; level < moneyLevels.length; level++) {
            if (remainSalary > moneyLevels[level]) {
                taxPay += (Math.min(remainSalary, moneyLevels[level + 1]) - moneyLevels[level]) * taxRate[level];
            }
        }
        System.out.println(Math.round(taxPay));
        
    }
}
