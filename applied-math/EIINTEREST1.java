import java.util.Scanner;

class EIINTEREST1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double interestRate = sc.nextDouble();
        int[] deposit = new int[12];
        double endMoney = 0;

        for (int month = 0; month < deposit.length; month++) {
            deposit[month] = sc.nextInt();
            endMoney += (deposit[month] * Math.pow(1 + interestRate, (12 - month)));
        }
        endMoney = Math.round(endMoney);
        System.out.println((long) endMoney);
        sc.close();
    }
}
