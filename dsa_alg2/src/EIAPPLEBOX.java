import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class EIAPPLEBOX {
    static InputReader reader = new InputReader(System.in);
    static StringBuilder sb = new StringBuilder();
    static long countInversion = 0;
    static long[] temp;

    public static void main(String[] args) {
        int numberOfTestCases = reader.nextInt();
        for (int i = 0; i < numberOfTestCases; i++) {
            int N = reader.nextInt();
            long A = reader.nextLong();
            long P = reader.nextLong();
            long[] numbers = createArray(N, A, P);
            temp = new long[N];
            mergeSort(numbers, 0, numbers.length);

            appendCountInversion();
        }
        System.out.println(sb);
    }

    static void appendCountInversion() {
        sb.append(countInversion).append('\n');
        countInversion = 0;
    }

    static void mergeSort(long[] numbers, int from, int to) {
        if (to - from < 2) {
            return;
        }

        int middle = (from + to) / 2;

        mergeSort(numbers, from, middle);
        mergeSort(numbers, middle, to);
        merge(numbers, from, middle, to);
    }

    static void merge(long[] numbers, int from, int middle, int to) {
        int left = from;
        int right = middle;
        int tempIndex = from;

        while (left < middle && right < to) {
            if (numbers[left] <= numbers[right]) {
                temp[tempIndex++] = numbers[left++];
            } else {
                temp[tempIndex++] = numbers[right++];
                countInversion += middle - left;
            }
        }

        while (left < middle) {
            temp[tempIndex++] = numbers[left++];
        }

        while (right < to) {
            temp[tempIndex++] = numbers[right++];
        }

        copyNumbers(temp, numbers, from, to);
    }

    static void copyNumbers(long[] source, long[] destination, int from, int to) {
        for (int i = from; i < to; i++) {
            destination[i] = source[i];
        }
    }

    static long[] createArray(int N, long A, long P) {
        long[] numbers = new long[N];
        int index = 0;
        numbers[index++] = (A * A) % P;
        for (; index < numbers.length; index++) {
            numbers[index] = (numbers[index - 1] * A) % P;
        }
        return numbers;
    }

    static void printArray(int[] array) {
        for (int number : array) {
            System.out.print(number + " ");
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
