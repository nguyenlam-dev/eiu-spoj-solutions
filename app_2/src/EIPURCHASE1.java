import java.util.Scanner;

class EIPURCHASE1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int valueItem = sc.nextInt();
        byte months = sc.nextByte();
        int paidMoney = sc.nextInt();
        int moneyPerMonth = sc.nextInt();
        int remainingDebt = valueItem - paidMoney;

        for (double interestRate = 0; interestRate < 1; interestRate += 0.00001){
            double debt = remainingDebt * Math.pow(1 + interestRate, months) - moneyPerMonth * ((Math.pow(1 + interestRate, months) - 1)) / ((1 + interestRate) - 1);
            if (debt >= 0){
                System.out.printf("%.3f", interestRate);
                break;
            }
        }
        sc.close();
    }
}