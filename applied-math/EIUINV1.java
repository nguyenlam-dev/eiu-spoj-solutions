import java.util.Scanner;

class EIUINV1 {
    static Scanner sc = new Scanner(System.in);
    static long totalMoney = sc.nextLong();
    static long deposits[] = inputArray();

    public static void main(String[] args) {
        double rate = binarySearch();
        System.out.printf("%.3f", rate);
    }

    static long[] inputArray() {
        long[] array = new long[12];
        for (int i = 0; i < array.length; i++) {
            array[i] = sc.nextLong();
        }
        return array;
    }

    static double totalMoney_Interest(double rate) {
        double sum = 0;
        for (int i = 0; i < deposits.length; i++) {
            sum += deposits[i] * Math.pow(1 + rate, 11 - i);
        }
        return sum;
    }

    static double binarySearch() {
        double low = 0;
        double high = 1;
        double middle = 0;
        while ((high - low) > 0.0000000001) {
            middle = (high + low) / 2;
            double temp = totalMoney_Interest(middle);
            if (temp < totalMoney) {
                low = middle;
            } else {
                high = middle;
            }
        }
        return middle;
    }
}
