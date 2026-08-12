import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Random;
import java.util.StringTokenizer;

class EIUQUISORT {
    static InputReader reader = new InputReader(System.in);
    static StringBuilder sb = new StringBuilder();
    static final boolean DEBUG = false;
    static Random rd = new Random();

    public static void main(String[] args) {
        int N = reader.nextInt();
        int[] integers = createArray(N);

        quickSort(integers, 0, integers.length - 1);

        append(integers);

        System.out.println(sb);
    }

    static void quickSort(int[] arrayA, int left, int right) {
        int i = left;
        int j = right;
        int pivot = arrayA[rd.nextInt(right - left + 1) + left];
        while (i <= j) {
            while (arrayA[i] < pivot) {
                i++;
            }
            while (pivot < arrayA[j]) {
                j--;
            }
            if (i <= j) {
                swap(arrayA, i++, j--);
            }
        }

        if (left < j) {
            quickSort(arrayA, left, j);
        }

        if (i < right) {
            quickSort(arrayA, i, right);
        }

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

    static void print(int[] array) {
        for (int i : array) {
            System.out.print(i + " ");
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
