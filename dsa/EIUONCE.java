import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

class EIUONCE {
    static InputReader reader = new InputReader(System.in);
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) {
        int numberOfTestCases = reader.nextInt();
        for (int i = 0; i < numberOfTestCases; i++) {
            process();
        }
        System.out.println(sb);
    }

    static void process() {
        int number = reader.nextInt();
        int[] numbers = new int[number];
        for (int i = 0; i < number; i++) {
            int inputNumber = reader.nextInt();
            numbers[i] = inputNumber;
        }
        Arrays.sort(numbers);
        checkDuplicateAndAppend(numbers);
    }

    static void checkDuplicateAndAppend(int[] numbers) {
        if (numbers[0] != numbers[1]) {
            sb.append(numbers[0] + " ");
        }
        for (int i = 1; i < numbers.length - 1; i++) {
            if (numbers[i] != numbers[i - 1] && numbers[i] != numbers[i + 1]) {
                sb.append(numbers[i] + " ");
            }
        }
        if (numbers[numbers.length - 1] != numbers[numbers.length - 2]) {
            sb.append(numbers[numbers.length - 1] + " ");
        }
        sb.append("\n");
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
    }
}
