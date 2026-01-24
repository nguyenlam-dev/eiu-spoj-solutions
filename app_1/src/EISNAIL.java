import java.util.Scanner;

class EISNAIL {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double a = sc.nextDouble();
        double b = sc.nextDouble();
        double v = sc.nextDouble();
        double nDays = Math.ceil((v - a) / (a - b));

        System.out.println((int) nDays + 1);
        sc.close();
    }
}
