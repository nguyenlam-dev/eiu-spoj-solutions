import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class EIDORM {
    static InputReader reader = new InputReader(System.in);

    public static void main(String[] args) {
        int rooms = reader.nextInt();
        int possibleLiving = 0;
        for (int i = 0; i < rooms; i++) {
            int currentLivings = reader.nextInt();
            int maxLivings = reader.nextInt();
            possibleLiving += (isPossibleLiving(currentLivings, maxLivings)) ? 1 : 0;
        }
        System.out.println(possibleLiving);
    }

    static boolean isPossibleLiving(int currentLivings, int maxLivings) {
        if (maxLivings - currentLivings >= 2) {
            return true;
        }
        return false;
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
