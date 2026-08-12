import java.util.Scanner;

class EIGROSS2_ver1 {
    final static long[] taxLevels = new long[] { 0, 11_000_000, 16_000_000, 21_000_000, 29_000_000, 43_000_000,
            63_000_000, 91_000_000, Long.MAX_VALUE };
    final static double[] taxRates = new double[] { 0, 0.05, 0.1, 0.15, 0.2, 0.25, 0.3, 0.35 };

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long netSalary = sc.nextLong();
        sc.close();
        System.out.println((long)Math.round(calculateGross(netSalary)));
    }

    static double calculateNetSalary(double salary) {
        double payTax = 0;
        for (int i = 0; i < taxRates.length; i++) {
            if (salary >= taxLevels[i]) {
                payTax += ((Math.min(salary, taxLevels[i + 1]) - taxLevels[i]) * taxRates[i]);
            }
        }
        return salary - payTax;
    }

    static double calculateGross(double netSalary) {
        double low = 0, high = Long.MAX_VALUE;
        double middle = 0;
        while (high - low > 0.001) {
            middle = (high + low) / 2;
            double temp = calculateNetSalary(middle);
            if (temp < netSalary) {
                low = middle;
            } else {
                high = middle;
            }
        }
        return low;
    }
}
