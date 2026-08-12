
import java.util.Scanner;

class EIUMADIS {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        long[] a = new long[n];
        long max = 0;

        long difference = 0;

        for (int i = 0; i < a.length; i++) {
            a[i] = sc.nextLong();
        }


        for (int i = 0; i < a.length; i++) {
            for (int j = i + 1; j < a.length; j++) {
                if (a[j] > a[i]) {
                    difference = a[j] - a[i];
                    if (max < difference) {
                        max = difference;
                    }
                } else {
                    break;
                }
            }

        }

        System.out.println(max);

        sc.close();
    }
}
