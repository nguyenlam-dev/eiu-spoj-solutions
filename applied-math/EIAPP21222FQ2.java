import java.util.Scanner;

class EIAPP21222FQ2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        var month = sc.nextShort();
        double totalSaving = 0;

        for (var i = 0; i < month; i++) {
            var deposit = sc.nextDouble();
            totalSaving += calculatingSaving(deposit, month - i);
        }

        long endMoney = Math.round(totalSaving);
        System.out.println((endMoney));
        sc.close();
    }

    static double[] interestRate = { 0, 0.039, 0.0392, 0.0395, 0.0399, 0.0404, 0.0554, 0.0572, 0.0592, 0.0614,
            0.0638, 0.0664, 0.0692 };

    static double calculatingSaving(double deposit, int month) {
        var year = month / 12;
        month = month % 12;
        return deposit * Math.pow(1 + interestRate[12], year) * (1 + interestRate[month] / 12 * month);
    }
}
