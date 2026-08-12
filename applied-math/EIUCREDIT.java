import java.util.Scanner;

class EIUCREDIT {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int totalTrading = sc.nextInt();
        double rate = sc.nextDouble();
        int period = sc.nextInt();
        int[] day = new int[period + 1];
        long[] money = new long[period + 1];
        
        for (int i = 0; i < totalTrading; i++) {
            int tradingDay = sc.nextInt();
            day[tradingDay] = tradingDay;
            money[tradingDay] += sc.nextLong();
        }
        sc.close();
        double balance = 0;
        double debt = 0;
        for (int i = 1; i < period; i++) {
            balance += money[i];
            if (balance < 0) {
                debt += (balance / 30 * rate);
            }
            if (i % 30 == 0) {
                balance += debt;
                debt = 0;
            }
        }
        System.out.println(balance);
    }

}