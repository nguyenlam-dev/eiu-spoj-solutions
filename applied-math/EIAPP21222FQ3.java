import java.util.Scanner;

class EIAPP21222FQ3 {
    static double[] interestRate = { 0, 0.039, 0.0392, 0.0395, 0.0399, 0.0404, 0.0554, 0.0572, 0.0592, 0.0614,
            0.0638, 0.0664, 0.0692 };

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double wantedMoney = sc.nextDouble();
        int monthTaking = sc.nextInt();
        sc.close();
        System.out.printf("%.4f", calculatingDeposit(wantedMoney, monthTaking));
    }

    static double calculatingDeposit(double wantedMoney, int month) {
        double interest = 0;
        int year = 0;
        int temp = 0;
        while (month > 0) {
            year = month / 12;
            temp = month % 12;
            interest += Math.pow(1 + interestRate[12], year) * (1 + interestRate[temp] / 12 * temp);
            month -= 1;
        }
        double deposit = wantedMoney / interest;
        return deposit;
    }

}