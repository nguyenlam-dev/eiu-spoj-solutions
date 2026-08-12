import java.util.Scanner;

class EIUBHOUSE {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        long houseWorth = sc.nextLong();
        long availableMoney = sc.nextLong();
        int months = sc.nextInt();
        double interestRate = sc.nextDouble() / 100;

        // remainingDebt must be in double type so mustPayMonthly can calculate in
        // double type and show up the decimal.
        double remainingDebt = houseWorth - availableMoney;
        double mustPayMonthly = remainingDebt / months;

        for (int i = 1; i <= months; i++) {
            double payEveryMonths = mustPayMonthly + remainingDebt * interestRate;
            remainingDebt -= mustPayMonthly;
            // Example: payEveryMonth = 9495.666.. -> Math.round -> 9496.00000000000001 (sai
            // số)
            payEveryMonths = Math.round(payEveryMonths);
            // Print out in long type 9496 -> 9496
            System.out.println(i + " " + (long) payEveryMonths);
        }
        sc.close();
    }
}
