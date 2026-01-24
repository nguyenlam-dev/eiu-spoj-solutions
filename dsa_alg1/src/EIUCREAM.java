import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class EIUCREAM {
    static InputReader reader = new InputReader(System.in);
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) {
        long initialSticks = reader.nextLong();
        int sticksRequiredForExchange = reader.nextInt();
        long totalSticks = calculateSticks(initialSticks, sticksRequiredForExchange);
        sb.append(totalSticks);
        System.out.println(sb);
    }

    static long calculateSticks(long remainingSticks, int sticksRequiredForExchange) {
        long totalSticks = remainingSticks;
        while (remainingSticks >= sticksRequiredForExchange) {
            long exchangedSticks = remainingSticks / sticksRequiredForExchange;
            totalSticks += exchangedSticks;
            remainingSticks = remainingSticks % sticksRequiredForExchange + exchangedSticks;
        }
        return totalSticks;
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