import java.util.Scanner;

public class EIPMOD {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        long base = scanner.nextLong();
        long exp = scanner.nextLong();
        long k = scanner.nextLong();

        long res = calculateRemainder(base, exp, k);
        System.out.print(res);
    }

    public static long calculateRemainder(long base, long exp, long k) {
        long result = 1;

        while (exp >= 1) {
            if (exp % 2 == 1) {
                result = (result * base) % k;
                exp--;
            } else {
                base = (base * base) % k;
                exp /= 2;
            }

        }

        return result;
    }
}
