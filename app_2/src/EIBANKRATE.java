import java.util.Scanner;

class EIBANKRATE {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        long money = sc.nextLong();
        byte months = sc.nextByte();
        double interestRate = 0.09 / 12 * months;

        double endMoney =  money * ( 1 + interestRate);

        System.out.println(endMoney);
        sc.close();
    }
}
