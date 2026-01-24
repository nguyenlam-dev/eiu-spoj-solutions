import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class EICREDI2 {
    static InputReader reader = new InputReader(System.in);
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) {
        int numOfStudent = reader.nextInt();
        for (int i = 0; i < numOfStudent; i++) {
            String name = reader.next();
            sb.append(name).append(" ");
            int numScore = reader.nextInt();
            calculateScoreAndAppend(numScore);
        }
        System.out.println(sb);
    }

    static void calculateScoreAndAppend(int nScores) {
        int total = 0;
        int count = 0;
        for (int i = 0; i < nScores; i++) {
            int score = reader.nextInt();
            if (score >= 50) {
                sb.append(score).append(" ");
                total += score;
                count++;
            }
        }
        if (total == 0) {
            sb.append(0).append("\n");
        } else {
            int average = total / count;
            sb.append(average).append("\n");
        }

    }

    public static class InputReader {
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
