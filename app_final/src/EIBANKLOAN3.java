import java.util.Scanner;

class EIBANKLOAN3 {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder();
        double carCost = sc.nextDouble();
        double couldPay = sc.nextDouble();
        int months = sc.nextInt();
        double rate = sc.nextDouble() / 12 / 100;
        double penaltyRate = sc.nextDouble() / 100;

        double monthlyPayment = carCost / months;

        double total = 0;
        for (int i = 1; i <= months; i++) {
            double interest = carCost * rate;
            double mustPay = Math.max(monthlyPayment * i - total, 0);
            double leftOver = couldPay - mustPay - interest;
            double prePay = leftOver / (1 + penaltyRate);
            total += mustPay + prePay;
            carCost -= (mustPay + prePay);
            if (carCost > 0) {
                sb.append(i).append(" ").append(Math.round(carCost)).append("\n");
            } else {
                sb.append(i).append(" ").append(0).append("\n");
                break;
            }
        }
        System.out.print(sb.toString().trim());
    }
}
