import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

class EIDRAW {
    static InputReader reader = new InputReader(System.in);
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) {
        int height = reader.nextInt();
        drawW(height);
        System.out.println(sb);
    }

    static String drawALineLeftRightSlash(int height, int index) {
        int horizontal = height * 2;
        String[] aHalfLine = new String[horizontal];
        Arrays.fill(aHalfLine, " ");
        aHalfLine[index] = "\\";
        aHalfLine[aHalfLine.length - 1 - index] = "/";
        String haflLine = String.join("", aHalfLine);
        return haflLine + haflLine + "\n";
    }

    static void drawW(int height) {
        for (int i = 0; i < height; i++) {
            sb.append(drawALineLeftRightSlash(height, i));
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
