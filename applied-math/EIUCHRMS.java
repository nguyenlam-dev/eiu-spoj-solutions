import java.util.Scanner;

class EIUCHRMS {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int billNum = sc.nextInt();
        long totalDiscount = 0;
        long totalValueBill = 0;

        int[] moneyLevel = new int[] { 2_000_000, 5_000_000, 10_000_000, 20_000_000, 50_000_000, 100_000_000,
                200_000_000, Integer.MAX_VALUE };
        double[] discountRate = new double[] { 0.03, 0.04, 0.05, 0.06, 0.07, 0.08, 0.09, 0.1 };

        for (int order = 0; order < billNum; order++) {
            int valueBill = sc.nextInt();
            totalValueBill += valueBill;
            
            for (int check = 0; check < discountRate.length; check++) {
                if (valueBill <= moneyLevel[check]) {
                    totalDiscount += valueBill * discountRate[check];
                    break;
                }
            }

        }

        double storeIncome = totalValueBill - totalDiscount;
        System.out.println(Math.round(storeIncome));
        sc.close();
    }
}
