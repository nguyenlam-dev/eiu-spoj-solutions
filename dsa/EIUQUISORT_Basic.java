import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class EIUQUISORT_Basic {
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

    static int partition(int[] arrayA, int low, int high) {
        int pivot = arrayA[high];
        int leftWall = low;

        for (int i = low; i < high; i++) {
            if (arrayA[i] <= pivot) {
                swap(arrayA, i, leftWall);
                leftWall++;
            }
        }
        if (DEBUG) {
            print(arrayA, low, high);
        }

        swap(arrayA, high, leftWall);

        if (DEBUG) {
            print(arrayA, low, high);
        }

        return leftWall;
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

    static void print(int[] array, int low, int high) {
        for (int i = low; i <= high; i++) {
            System.out.print(array[i] + " ");
        }
        System.out.println();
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
