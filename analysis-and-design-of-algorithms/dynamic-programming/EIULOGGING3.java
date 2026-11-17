import java.util.Scanner;

// https://oj.eiu.edu.vn/problem/eiulogging3
public class EIULOGGING3 {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int n = sc.nextInt();
        int[] treeVals = inputArray(n);

        long[] maxVals = new long[n + 2];
        long[] counts = new long[n + 2];

        maxVals[0] = 0;
        maxVals[1] = 0;

        counts[0] = 1;
        counts[1] = 1;

        for (int i = 2; i < maxVals.length; i++) {
            if (maxVals[i - 1] > maxVals[i - 2] + treeVals[i - 2]) {
                maxVals[i] = maxVals[i - 1];
                counts[i] = counts[i - 1];
            } else if (maxVals[i - 1] < maxVals[i - 2] + treeVals[i - 2]) {
                maxVals[i] = maxVals[i - 2] + treeVals[i - 2];
                counts[i] = counts[i - 2];
            } else {
                maxVals[i] = maxVals[i - 1];
                counts[i] = (counts[i - 1] + counts[i - 2]) % 1000000007L;
            }
        }

        System.out.print(maxVals[n + 1] + " " + counts[n + 1]);
    }

    static int[] inputArray(int n) {
        int[] arr = new int[n];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        return arr;
    }
}
