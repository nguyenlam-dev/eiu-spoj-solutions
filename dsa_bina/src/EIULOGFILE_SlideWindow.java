import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class EIULOGFILE_SlideWindow {
    static final long TEN_MINUTES = 600_000;
    static InputReader reader = new InputReader();

    public static void main(String[] args) {
        int numberOfLogFiles = reader.nextInt();
        long[] logFiles = new long[numberOfLogFiles];
        for (int i = 0; i < logFiles.length; i++) {
            logFiles[i] = reader.nextLong();
        }

        Arrays.sort(logFiles);

        long count = 0;
        int j = 0;
        for (int i = 0; i < logFiles.length; i++) {
            while (j < logFiles.length && logFiles[j] - logFiles[i] <= TEN_MINUTES) {
                j++;
            }
            count += (j - i - 1);
        }

        System.out.println(count);
    }

    static class InputReader {
        BufferedReader reader;
        StringTokenizer tokenizer;

        public InputReader() {
            reader = new BufferedReader(new InputStreamReader(System.in));
            tokenizer = null;
        }

        public String next() {
            while (tokenizer == null || !tokenizer.hasMoreTokens()) {
                try {
                    tokenizer = new StringTokenizer(reader.readLine());
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            return tokenizer.nextToken();
        }

        public int nextInt() {
            return Integer.parseInt(next());
        }

        public long nextLong() {
            return Long.parseLong(next());
        }
    }
}
