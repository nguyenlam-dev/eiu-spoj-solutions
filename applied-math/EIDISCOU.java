import java.util.Scanner;

class EIDISCOU {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        var totalValue = sc.nextLong();

        long[] moneyLevel = new long[] {0, 2_000_000, 10_000_000, 50_000_000, 100_000_000, 200_000_000, 500_000_000, Long.MAX_VALUE};
        double[] discountRate = new double[] { 0, 0.03, 0.05, 0.07, 0.10, 0.12, 0.15 };

        for (int i = moneyLevel.length - 1; i >= 0; i--) {
            if (totalValue > moneyLevel[i]){
                totalValue -= (Math.min(totalValue,moneyLevel[i + 1]) - moneyLevel[i]) * discountRate[i];
            }
        }

        System.out.println((totalValue));

        sc.close();
    }
}