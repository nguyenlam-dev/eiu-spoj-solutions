import java.util.Scanner;

class EIUPASSBOOK {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double passbook = sc.nextDouble();
        int n = sc.nextInt();
        int m = sc.nextInt();
        double rate1 = sc.nextDouble() / 100;
        double rate2 = sc.nextDouble() / 100;
        double result = (passbook * (1 + rate1 / 12 * n)) / (Math.pow(1 + rate2, (n - m) / 12)
                * (1 + rate2 / 12 * ((n - m) % 12)));
        if (passbook > result) {
            System.out.println((long) Math.round(passbook));
        } else {
            System.out.println((long) Math.round(result));
        }
        sc.close();
    }
}