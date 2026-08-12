import java.util.Scanner;

class EIPURCHASE3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int valueItem = sc.nextInt();
        int paidMoney = sc.nextInt();
        byte months = sc.nextByte();
        double interestRate = sc.nextDouble();
        int remainingDebt = valueItem - paidMoney;
        
        double moneyPerMonth =(int) ((remainingDebt * Math.pow(1 + interestRate, months) * (interestRate)) / (Math.pow(1 + interestRate, months) - 1));
        moneyPerMonth = Math.round(moneyPerMonth);
        System.out.println((int) moneyPerMonth);
        sc.close();
    }
}
