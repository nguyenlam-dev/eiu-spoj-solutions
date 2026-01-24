import java.util.Scanner;

class EIUFF {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double rate = sc.nextDouble() / 100;
        double imflationRate = sc.nextDouble() / 100;
        double withdraw = sc.nextDouble();
        int months = sc.nextInt();
        sc.close();
        double needEarn = 0;
        for (int i = 1; i < months; i++) {
            needEarn += withdraw / Math.pow(1 + rate, i);
            withdraw *= (1 + imflationRate);
        }
        
        System.out.printf("%.4f", needEarn);
    }
}

    
