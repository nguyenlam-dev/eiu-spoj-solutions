import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

class EIUPH010 {
    static InputReader reader = new InputReader(System.in);
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) {
        int nIntegers = reader.nextInt();
        int[] numbers = new int[nIntegers];
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = reader.nextInt();
        }
        Arrays.sort(numbers);
        findTheMostOccurringSmallestNumber(numbers);
        System.out.println(sb);
    }

    static void findTheMostOccurringSmallestNumber(int[] numbers) {
        int mostOccurNumber = 0;
        int countOccur = 0;
        int tempOccurNumber = numbers[0];
        int tempCount = 0;
        for (int i = 0; i < numbers.length; i++) {
            if (tempOccurNumber == numbers[i]) {
                tempCount += 1;
            } else {
                tempOccurNumber = numbers[i];
                tempCount = 1;
            }
            if (countOccur < tempCount) {
                countOccur = tempCount;
                mostOccurNumber = tempOccurNumber;
            }
        }
        sb.append(mostOccurNumber + " " + countOccur);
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
