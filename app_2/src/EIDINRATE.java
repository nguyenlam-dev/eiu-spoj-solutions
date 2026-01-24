import java.util.Scanner;

class EIDINRATE {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuilder sb = new StringBuilder();

        int testCases = sc.nextInt();
        short years = 0;

        for (int i = 0; i < testCases; i++) {
            double money = sc.nextDouble(); 
            double interestRate = sc.nextDouble();
            double endMoney = sc.nextDouble();

            years = (short) Math.ceil(Math.log(endMoney/money) / Math.log(1 + interestRate / 100));
            sb.append(years).append("\n");
        }

        System.out.print(sb);
        sc.close();
    }
}
