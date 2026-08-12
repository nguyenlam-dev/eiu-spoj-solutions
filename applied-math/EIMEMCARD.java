import java.text.DecimalFormat;
import java.util.Scanner;

class EIMEMCARD {
    static Scanner sc = new Scanner(System.in);
    static long[] threshold = new long[] { 0, 1_000_000, 20_000_000, 50_000_000, 200_000_000 };
    static double[] discountRate = new double[] { 0, 0.02, 0.03, 0.05, 0.07 };

    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder();
        int purchasedItemNumbers = sc.nextInt();
        double totalPurchase = 0;

        for (int i = 0; i < purchasedItemNumbers; i++) {
            double price = sc.nextDouble();

            double discount = 0;
            for (int j = 0; j < threshold.length; j++) {
                if (totalPurchase >= threshold[j]) {
                    discount = price * discountRate[j];
                }
            }

            totalPurchase += price;
            discount = (double) Math.round(discount * 100) / 100;
            DecimalFormat df = new DecimalFormat("#.##");

            if ((double) discount - (long) discount != 0) {
                if (discount < 10_000_000) {
                    sb.append(discount).append(" ");
                } else {
                    sb.append(df.format(discount)).append(" ");
                }
            } else {
                sb.append((long) discount).append(" ");
            }

        }
        System.out.println(sb.toString().trim());
    }
}
