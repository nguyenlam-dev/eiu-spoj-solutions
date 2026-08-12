import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

class EIUQUISORT_MOM {
    static InputReader reader = new InputReader(System.in);
    static StringBuilder sb = new StringBuilder();
    static final boolean DEBUG = false;

    public static void main(String[] args) {
        int N = reader.nextInt();
        int[] integers = createArray(N);

        quickSort(integers, 0, integers.length - 1);

        append(integers);

        System.out.println(sb);
    }

    static void quickSort(int[] arrayA, int low, int high) {
        if (low < high) {
            int pivotLocation = partition(arrayA, low, high);
            quickSort(arrayA, low, pivotLocation - 1);
            quickSort(arrayA, pivotLocation + 1, high);
        }
    }

    static int partition(int[] arr, int low, int high) {
        int pivotValue = medianOfMedians(arr, low, high);

        int pivotIndex = low;
        for (int i = low; i <= high; i++) {
            if (arr[i] == pivotValue) {
                pivotIndex = i;
                break;
            }
        }
        swap(arr, pivotIndex, high);

        int leftWall = low;
        for (int i = low; i < high; i++) {
            if (arr[i] <= pivotValue) {
                swap(arr, i, leftWall);
                leftWall++;
            }
        }
        swap(arr, high, leftWall);
        return leftWall;
    }

    static int medianOfMedians(int[] array, int low, int high) {
        int n = high - low + 1;

        if (n <= 5) {
            Arrays.sort(array, low, high + 1);
            return array[low + n / 2];
        }

        int numMedians = (n + 4) / 5; // +4 vì 11 + 4 = 15 -> 15 / 3 thì nhóm có 1 phần tử vẫn được tính là 1 nhóm
        int[] medians = new int[numMedians];

        for (int i = 0; i < numMedians; i++) {
            int subLow = low + i * 5;
            int subHigh = subLow + 4;
            if (subHigh > high)
                subHigh = high;

            Arrays.sort(array, subLow, subHigh + 1);
            medians[i] = array[subLow + (subHigh - subLow) / 2];
        }

        return medianOfMedians(medians, 0, numMedians - 1);
    }

    static void swap(int array[], int index1, int index2) {
        int temp = array[index1];
        array[index1] = array[index2];
        array[index2] = temp;
    }

    static void append(int[] array) {
        for (int i = 0; i < array.length; i++) {
            sb.append(array[i]).append('\n');
        }
    }

    static int[] createArray(int N) {
        int[] array = new int[N];
        for (int i = 0; i < N; i++) {
            array[i] = reader.nextInt();
        }
        return array;
    }

    static class InputReader {
        StringTokenizer tokenizer;
        BufferedReader reader;
        String token;
        String temp;

        public InputReader(InputStream stream) {
            tokenizer = null;
            reader = new BufferedReader(new InputStreamReader(stream));
        }

        public InputReader(FileInputStream stream) {
            tokenizer = null;
            reader = new BufferedReader(new InputStreamReader(stream));
        }

        public String nextLine() throws IOException {
            return reader.readLine();
        }

        public String next() {
            while (tokenizer == null || !tokenizer.hasMoreTokens()) {
                try {
                    if (temp != null) {
                        tokenizer = new StringTokenizer(temp);
                        temp = null;
                    } else {
                        tokenizer = new StringTokenizer(reader.readLine());
                    }
                } catch (IOException e) {
                }
            }
            return tokenizer.nextToken();
        }

        public double nextDouble() {
            return Double.parseDouble(next());
        }

        public int nextInt() {
            return Integer.parseInt(next());
        }

        public long nextLong() {
            return Long.parseLong(next());
        }

        public float nextFloat() {
            return Float.parseFloat(next());
        }
    }
}
