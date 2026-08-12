import java.util.*;

public class EIUMINDIST_Version2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        int K = sc.nextInt();
        int[] arr = new int[N];

        for (int i = 0; i < N; i++) {
            arr[i] = sc.nextInt();
        }

        Arrays.sort(arr);

        int left = 0;
        int right = arr[N - 1] - arr[0];
        int result = 0;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (canPlace(arr, K, mid)) {
                result = mid;
                left = mid + 1; // thử khoảng cách lớn hơn
            } else {
                right = mid - 1; // giảm khoảng cách
            }
        }

        System.out.println(result);
        sc.close();
    }

    // Kiểm tra xem có thể chọn K phần tử cách nhau ít nhất "dist"
    static boolean canPlace(int[] arr, int K, int dist) {
        int count = 1;
        int last = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] - last >= dist) {
                count++;
                last = arr[i];
            }
            if (count >= K)
                return true;
        }

        return false;
    }
}
