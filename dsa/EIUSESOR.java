import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class EIUSESOR {
    static InputReader reader = new InputReader(System.in);
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) {
        int N = reader.nextInt();
        String dataType = reader.next();
        switch (dataType) {
            case "double":
                Double[] doubleArray = new Double[N];
                for (int i = 0; i < N; i++) {
                    doubleArray[i] = reader.nextDouble();
                }
                selectionSort(doubleArray);
                append(doubleArray);
                break;
            case "int":
                Integer[] integerArray = new Integer[N];
                for (int i = 0; i < N; i++) {
                    integerArray[i] = reader.nextInt();
                }
                selectionSort(integerArray);
                append(integerArray);
                break;
            case "long":
                Long[] longArray = new Long[N];
                for (int i = 0; i < N; i++) {
                    longArray[i] = reader.nextLong();
                }
                selectionSort(longArray);
                append(longArray);
                break;
            case "float":
                Float[] floatArray = new Float[N];
                for (int i = 0; i < N; i++) {
                    floatArray[i] = reader.nextFloat();
                }
                selectionSort(floatArray);
                append(floatArray);
                break;
            default:
                break;
        }
        System.out.println(sb);
    }

    static <T extends Number> void append(T[] array) {
        for (int i = 0; i < array.length; i++) {
            sb.append(array[i]).append(" ");
        }
    }

    static <T extends Number & Comparable<T>> void selectionSort(T[] array) {
        for (int i = 0; i < array.length; i++) {
            int currentMinimumIndex = i;
            int currentItem = i + 1;
            for (int j = currentItem; j < array.length; j++) {
                if (array[currentMinimumIndex].compareTo(array[j]) > 0) {
                    currentMinimumIndex = j;
                }
            }
            T temp = array[i];
            array[i] = array[currentMinimumIndex];
            array[currentMinimumIndex] = temp;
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