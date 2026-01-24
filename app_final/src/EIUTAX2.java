import java.util.Scanner;

class EIUTAX2 {
    final static long[] taxLevels = new long[] { 0, 5_000_000, 10_000_000, 18_000_000, 32_000_000, 52_000_000,
            80_000_000, Long.MAX_VALUE };
    final static double[] taxRates = new double[] { 0, 0.05, 0.1, 0.15, 0.2, 0.25, 0.3, 0.35 };

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long salary = sc.nextLong();
        sc.close();
        long afterPersonalRelief = salary - 11_000_000;
        long payTax = Math.round(calculateTax(afterPersonalRelief));
        System.out.println(payTax);
    }

    static double calculateTax(double salary) {
        double payTax = 0;
        for (int i = 0; i < taxLevels.length - 1; i++) {
            if (salary >= taxLevels[i]) {
                payTax += ((Math.min(salary, taxLevels[i + 1]) - taxLevels[i]) * taxRates[i + 1]);
            }
        }
        return payTax;
    }
}
