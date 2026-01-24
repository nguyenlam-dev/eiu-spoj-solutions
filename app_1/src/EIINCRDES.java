
import java.util.Scanner;

class EIINCRDES {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        int temp1 = 0;
        int temp2 = 0;

        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] == arr[i + 1]) {
                System.out.println("none");
                break;
            }
            if (arr[i] < arr[i + 1]) {
                temp1 += 1;
            }
            if (arr[i] > arr[i + 1]) {
                temp2 += 1;
            }
        }
        if (temp1 != 0 && temp2 != 0) {
            System.out.println("none");
        }
        if (temp1 == arr.length - 1) {
            System.out.println("increasing");
        }
        if (temp2 == arr.length - 1) {
            System.out.println("decreasing");
        }

        sc.close();
    }

}