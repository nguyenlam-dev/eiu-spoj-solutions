import java.util.Scanner;

class EIAPP21222FQ1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double initialMoney = sc.nextDouble();
        short months = sc.nextShort();
        double endMoney = initialMoney;
        int fullYears = months / 12;
        int redundantMonths = months % 12;

        double[] interestRate = { 0.039, 0.0392, 0.0395, 0.0399, 0.0404, 0.0554, 0.0572, 0.0592, 0.0614,
                0.0638, 0.0664, 0.0692 };

        // endMoney = endMoney * (1 + interestRate[11])^fullYears * (1 +
        // interestRate[redundantMonths] / 12 * redundantMonths);

        endMoney = endMoney * Math.pow(1 + interestRate[11], fullYears)
                * (1 + interestRate[redundantMonths] / 12 * redundantMonths);
        endMoney = Math.round(endMoney);

        System.out.println((long) endMoney);
        sc.close();
    }
}