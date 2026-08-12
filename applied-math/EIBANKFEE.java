import java.util.Scanner;

class EIBANKFEE {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double money = sc.nextDouble();
        int chequeQuantity = sc.nextInt();
        int[] accBalance = new int[] { 500, 2000, 5000 };
        double[] feeEveryMonth = new double[] { 12, 7.5, 5 };
        double[] feeChecking = new double[] { 0.2, 0.2, 0.1 };
        double payment = 0;

        if (money < 5000) {
            for (int i = 0; i < accBalance.length; i++) {
                if (money < accBalance[i]) {
                    payment = (double) (feeEveryMonth[i] + feeChecking[i] * chequeQuantity);
                    break;
                }
            }
        }

        System.out.println(payment);
        sc.close();
    }
}