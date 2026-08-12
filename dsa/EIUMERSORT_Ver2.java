import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class EIUMERSORT_Ver2 {
    static InputReader reader = new InputReader(System.in);
    static StringBuilder sb = new StringBuilder();
    static int countInversion = 0;

    public static void main(String[] args) {
        int N = reader.nextInt();
        int[] numbers = createArray(N);
        mergeSort(numbers, 0, numbers.length - 1);
        // output(numbers);
    }

    static void output(int[] numbers) {
        for (int number : numbers) {
            sb.append(number).append(" ");
        }
        System.out.println(sb);
    }

    static void mergeSort(int[] numbers, int start, int end) {
        if (start >= end)
            return;
        int middle = (start + end) / 2;

        System.out.println("----------");
        System.out.println("Left:");
        print(numbers, start, middle);
        System.out.println("Right:");
        print(numbers, middle + 1, end);

        mergeSort(numbers, start, middle);
        mergeSort(numbers, middle + 1, end);
        merge(numbers, start, middle, end);

    }

    static void merge(int[] numbers, int start, int middle, int end) {
        int i = start;
        int j = middle + 1;
        int k = 0;
        int[] tempArray = new int[end - start + 1];

        System.out.println("----------\nTemp Array In Merge Process: ");
        while (i <= middle && j <= end) {
            if (numbers[i] <= numbers[j]) {
                tempArray[k++] = numbers[i++];
            } else {
                tempArray[k++] = numbers[j++];
                countInversion += middle + 1 - i;
            }
        }
        System.out.println("Count Inversion: " + countInversion);

        print(tempArray, 0, tempArray.length - 1);
        while (i <= middle) {
            tempArray[k++] = numbers[i++];
        }
        print(tempArray, 0, tempArray.length - 1);
        while (j <= end) {
            tempArray[k++] = numbers[j++];
        }
        print(tempArray, 0, tempArray.length - 1);
        int count = 0;
        for (int l = start; l <= end; l++) {
            numbers[l] = tempArray[count++];
        }

        System.out.println("----------\nNumbers[] After Merge Sort:");
        print(numbers, 0, numbers.length - 1);
    }

    static void print(int[] array, int from, int to) {
        for (int i = from; i <= to; i++) {
            System.out.print(array[i] + " ");
        }
        System.out.println();
    }

    static int[] createArray(int N) {
        int[] numbers = new int[N];
        for (int i = 0; i < N; i++) {
            numbers[i] = reader.nextInt();
        }
        return numbers;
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
