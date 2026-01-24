import java.util.Scanner;

class EIWIFI {
    public static void main(String[] args) {
        Scanner sc =  new Scanner(System.in);
        int testCase = sc.nextInt();
        for (int i = 0; i < testCase; i++) {
            double rows = sc.nextDouble() - 2;
            double columns = sc.nextDouble() - 2;
            double APs = Math.ceil(rows / 3) * Math.ceil(columns / 3);
            System.out.println(Math.round(APs));
        }
        sc.close();
    }
}
