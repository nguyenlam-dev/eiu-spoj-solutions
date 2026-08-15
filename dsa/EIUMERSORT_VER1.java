import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class EIUMERSORT_VER1 {
    static InputReader reader = new InputReader(System.in);
    static StringBuilder sb = new StringBuilder();
    static final boolean DEBUG = false;

    public static void main(String[] args) {
        int nNumbers = reader.nextInt();
        int[] numbers = new int[nNumbers];
        for (int i = 0; i < nNumbers; i++) {
            numbers[i] = reader.nextInt();
        }

        numbers = mergeSort(numbers);

        append(numbers);

        System.out.println(sb);
    }

    static int[] mergeSort(int[] arrayA) {
        if (arrayA.length <= 1) {
            return arrayA;
        }

        int middle = arrayA.length / 2;

        int[] arrayOne = copyArray(arrayA, 0, middle - 1);
        int[] arrayTwo = copyArray(arrayA, middle, arrayA.length - 1);

        if (DEBUG) {
            System.out.println("Left:");
            printArray(arrayOne);
            System.out.println("Right:");
            printArray(arrayTwo);
        }

        arrayOne = mergeSort(arrayOne);
        arrayTwo = mergeSort(arrayTwo);

        return merge(arrayOne, arrayTwo);
    }

    static int[] merge(int[] arrayA, int[] arrayB) {
        int[] arrayC = new int[arrayA.length + arrayB.length];

        int indexA = 0;
        int indexB = 0;
        int indexC = 0;

        while (arrayA.length > indexA && arrayB.length > indexB) {
            if (arrayA[indexA] > arrayB[indexB]) {
                arrayC[indexC++] = arrayB[indexB++];
            } else {
                arrayC[indexC++] = arrayA[indexA++];
            }
        }

        while (arrayA.length > indexA) {
            arrayC[indexC++] = arrayA[indexA++];
        }

        while (arrayB.length > indexB) {
            arrayC[indexC++] = arrayB[indexB++];
        }

        return arrayC;
    }

    static int[] copyArray(int[] arrayA, int startIndex, int endIndex) {
        int length = endIndex - startIndex + 1;
        int[] array = new int[length];
        int index = 0;

        for (int i = startIndex; i <= endIndex; i++) {
            array[index++] = arrayA[i];
        }

        return array;
    }

    static void printArray(int[] arrayA) {
        for (int i = 0; i < arrayA.length; i++) {
            System.out.print(arrayA[i] + " ");
        }
        System.out.println();
    }

    static void append(int[] arrayA) {
        for (int i = 0; i < arrayA.length; i++) {
            sb.append(arrayA[i]).append(' ');
        }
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
