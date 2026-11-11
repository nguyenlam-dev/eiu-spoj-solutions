import java.util.Scanner;

public class EIUGUESSNUM {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        long a = scanner.nextLong();
        long b = scanner.nextLong();
        binarySearch(a, b);
    }

    public static void binarySearch(long a, long b) {
        if (a > b) {
            return;
        }

        long mid = (a + b) / 2;

        System.out.println(mid);
        System.out.flush();
        String response = scanner.next();

        if (response.equals("LOW")) {
            binarySearch(mid + 1, b);
        } else if (response.equals("HIGH")) {
            binarySearch(a, mid - 1);
        } else {
            return;
        }
    }
}
