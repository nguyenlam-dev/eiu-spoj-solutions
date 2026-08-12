import java.util.Scanner;

class EIUFF2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double rate = sc.nextDouble() / 100;
        double imflationRate = sc.nextDouble() / 100;
        double withdraw = sc.nextDouble();
        double minimumAmount = withdraw / (rate - imflationRate);
        sc.close();
        System.out.println((long)Math.ceil(minimumAmount));
    }
}
