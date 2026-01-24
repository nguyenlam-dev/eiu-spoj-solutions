import java.util.Scanner;

class CHITEST1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int nTestCase = sc.nextInt();
        for (int i = 0; i < nTestCase; i++) {
            float n1 = sc.nextFloat();
            float n2 = sc.nextFloat();
            float sum = n1 + n2;
            System.out.printf("%.6f\n", sum);
        }
        sc.close();
    }

}