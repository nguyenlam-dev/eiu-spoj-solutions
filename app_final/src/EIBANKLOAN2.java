import java.util.Scanner;

class EIBANKLOAN2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double houseWorth = sc.nextDouble();
        double payPerMonth = sc.nextDouble();
        double interestRateYear = sc.nextDouble() / 100;
        double interestPayMonth = 0;
        double payDebt = 0;
        int monthPayOff = 0;
        sc.close();
        double interestRateMonth = interestRateYear / 12;
        while (houseWorth > 0) {
            interestPayMonth = houseWorth * interestRateMonth;
            payDebt = payPerMonth - interestPayMonth;
            houseWorth -= payDebt;
            monthPayOff += 1;
        }
        System.out.println(monthPayOff);
    }
}
