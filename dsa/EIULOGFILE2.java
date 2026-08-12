import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class EIULOGFILE2 {
    static InputReader reader = new InputReader(System.in);
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) {
        int numberOfLogs = reader.nextInt();
        int numberOfEvents = reader.nextInt();

        long[] logFiles = new long[numberOfLogs];
        for (int i = 0; i < logFiles.length; i++) {
            logFiles[i] = reader.nextLong();
        }
        Arrays.sort(logFiles);

        long[] eventRequests = new long[numberOfEvents];
        for (int i = 0; i < eventRequests.length; i++) {
            eventRequests[i] = reader.nextLong();
        }

        for (int i = 0; i < eventRequests.length; i++) {
            int index = Arrays.binarySearch(logFiles, eventRequests[i]);
            if (index >= 0) {
                sb.append(logFiles[index]).append(" ");
            } else {
                index = ~index;
                if (index >= logFiles.length) {
                    sb.append("-1").append(" ");
                } else {
                    sb.append(logFiles[index]).append(" ");
                }
            }
        }

        System.out.println(sb);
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
