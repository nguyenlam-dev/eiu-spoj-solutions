import java.util.Random;
import java.util.Scanner;

public class EIUBOLTSANDNUTS {
    static final int BOLT_SMALLER = -1;
    static final int MATCH = 0;
    static final int BOLT_LARGER = 1;

    static Scanner sc = new Scanner(System.in);
    static Random random = new Random();

    public static void main(String[] args) {
        int n = sc.nextInt();

        // Arrays hold ids (1..n), not sizes.
        int[] bolts = new int[n];
        int[] nuts = new int[n];
        for (int i = 0; i < n; i++) {
            bolts[i] = i + 1;
            nuts[i] = i + 1;
        }

        matchPairs(bolts, nuts, 0, n - 1);

        // After matching: bolts[i] fits nuts[i] for every i.
        int[] nutOfBolt = new int[n + 1];
        for (int i = 0; i < n; i++) {
            nutOfBolt[bolts[i]] = nuts[i];
        }

        StringBuilder sb = new StringBuilder("!");
        for (int bolt = 1; bolt <= n; bolt++) {
            sb.append(' ').append(nutOfBolt[bolt]);
        }
        System.out.println(sb);
        System.out.flush();
    }

    static void matchPairs(int[] bolts, int[] nuts, int low, int high) {
        if (low >= high) {
            return;
        }

        int pivotIndex = low + random.nextInt(high - low + 1);
        int pivotBolt = bolts[pivotIndex];

        // Both arrays have the same number of items smaller than the pivot pair,
        // so the matching bolt and nut end up at the same position.
        int pivotPos = partitionNuts(nuts, low, high, pivotBolt);
        partitionBolts(bolts, low, high, pivotIndex, nuts[pivotPos]);

        matchPairs(bolts, nuts, low, pivotPos - 1);
        matchPairs(bolts, nuts, pivotPos + 1, high);
    }

    // Partitions nuts[low..high] around boltId and returns the final position
    // of the nut that fits it.
    static int partitionNuts(int[] nuts, int low, int high, int boltId) {
        int smallerEnd = low; // nuts[low..smallerEnd-1] are smaller than the bolt
        int j = low;
        while (j < high) {
            int result = compare(boltId, nuts[j]);
            if (result == MATCH) {
                // Park the matching nut at the end; the nut swapped in is re-checked.
                swap(nuts, j, high);
            } else {
                if (result == BOLT_LARGER) {
                    swap(nuts, smallerEnd++, j);
                }
                j++;
            }
        }
        swap(nuts, smallerEnd, high);
        return smallerEnd;
    }

    // Partitions bolts[low..high] around nutId. bolts[pivotIndex] is already
    // known to fit nutId, so it is never compared.
    static void partitionBolts(int[] bolts, int low, int high, int pivotIndex, int nutId) {
        swap(bolts, pivotIndex, high);
        int smallerEnd = low;
        for (int j = low; j < high; j++) {
            if (compare(bolts[j], nutId) == BOLT_SMALLER) {
                swap(bolts, smallerEnd++, j);
            }
        }
        swap(bolts, smallerEnd, high);
    }

    static int compare(int boltId, int nutId) {
        System.out.println(boltId + " " + nutId);
        System.out.flush();
        return sc.nextInt();
    }

    static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}
