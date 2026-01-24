import java.util.Scanner;

class EIBANKFEE2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int accQuantity = sc.nextInt();
        double totalCheque = 0;
        double totalPayment = 0;

        int[] moneyLevel = new int[] { 500, 2000, 5000 };
        double[] feeEveryMonth = new double[] { 12, 7.5, 5 };
        double[] feeChecking = new double[] { 0.2, 0.2, 0.1 };

        for (int i = 0; i < accQuantity; i++) {
            double money = sc.nextDouble();
            double chequeQuantity = sc.nextDouble();
            totalCheque += chequeQuantity;
            double payment = 0;

            for (int j = 0; j < moneyLevel.length; j++) {
                if (money < moneyLevel[j]) {
                    payment = (double) (feeEveryMonth[j] + (feeChecking[j] * chequeQuantity));
                    break;
                }
            }

            totalPayment += payment;
        }
        System.out.print(totalPayment / totalCheque);

        sc.close();
    }
}
