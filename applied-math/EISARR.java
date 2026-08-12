import java.util.Scanner;

class EISARR {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int n = sc.nextInt();
        int k = sc.nextInt();
        int[] array = input(n);
        int result = maxSubarraySum(array, n, k);
        System.out.println(result);
    }

    static int[] input(int number) {
        int[] array = new int[number];
        for (int i = 0; i < array.length; i++) {
            array[i] = sc.nextInt();
        }
        return array;
    }

    static int maxSubarraySum(int[] array, int n, int k) {
        int currentSum = 0;
        for (int i = 0; i < k; i++) {
            currentSum += array[i];
        }

        int maxSum = currentSum;
        for (int i = k; i < n; i++) {
            currentSum = currentSum - array[i - k] + array[i];
            if (currentSum > maxSum) {
                maxSum = currentSum;
            }
        }

        return maxSum;
    }
}
