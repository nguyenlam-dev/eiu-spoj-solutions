import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class EIUPH014 {
    static InputReader reader = new InputReader(System.in);
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) {
        int nIntegers = -1;
        while (nIntegers != 0) {
            nIntegers = reader.nextInt();
            if (nIntegers == 0) {
                break;
            }
            int[] numbers = new int[nIntegers];
            for (int i = 0; i < numbers.length; i++) {
                numbers[i] = reader.nextInt();
            }
            if (isAllElementsEqual(numbers)) {
                sb.append(0 + "\n");
                continue;
            }
            int index = 0;
            int count = 0;
            for (; index < 1000; index++) {
                count += 1;
                numbers = recreateArray(numbers);
                if (isAllElementsEqual(numbers)) {
                    sb.append(count + "\n");
                    break;
                } else {
                }
            }
            if (index == 1000) {
                sb.append(-1 + "\n");
            }
        }
        System.out.println(sb);
    }

    static boolean isAllElementsEqual(int[] numbers) {
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[0] != numbers[i]) {
                return false;
            }
        }
        return true;
    }

    static boolean isNegativeNumber(int number) {
        if (number < 0) {
            return true;
        }
        return false;
    }

    static void addNewNumber(int[] newNumbers, int newNumber, int index) {
        if (isNegativeNumber(newNumber)) {
            newNumber *= -1;
            newNumbers[index] = newNumber;
        } else {
            newNumbers[index] = newNumber;
        }
    }

    static int[] recreateArray(int[] numbers) {
        int[] newNumbers = new int[numbers.length];
        int i = 0;
        for (; i < numbers.length - 1; i++) {
            int newNumber = numbers[i] - numbers[i + 1];
            addNewNumber(newNumbers, newNumber, i);
        }
        int newLastNumber = numbers[i] - numbers[0];
        addNewNumber(newNumbers, newLastNumber, i);
        return newNumbers;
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
