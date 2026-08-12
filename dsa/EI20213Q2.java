import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Map;
import java.util.Set;
import java.util.StringTokenizer;
import java.util.TreeMap;

class EI20213Q2 {
    static InputReader reader = new InputReader(System.in);
    static StringBuilder stringBuilder = new StringBuilder();

    public static void main(String[] args) throws Exception {
        int nIntegers = reader.nextInt();
        Map<Integer, Integer> numbers = new TreeMap<>();
        for (int i = 0; i < nIntegers; i++) {
            int number = reader.nextInt();
            numbers.put(number, numbers.getOrDefault(number, 0) + 1);
        }
        appendNumbers(numbers, nIntegers);
        System.out.println(stringBuilder);
    }

    static void appendNumbers(Map<Integer, Integer> numbers, int nIntegers) {
        Set<Integer> keySet = numbers.keySet();
        for (Integer key : keySet) {
            stringBuilder.append(key).append(" ").append(numbers.get(key)).append("\n");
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
    }
}
