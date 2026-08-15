import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Collections;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

class EIUMEDARRAY4_PRIORITYQUEUE {
    static InputReader reader = new InputReader(System.in);
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) {
        int nTestCase = reader.nextInt();
        for (int i = 0; i < nTestCase; i++) {
            int N = reader.nextInt();
            long A = reader.nextLong();
            long P = reader.nextLong();
            int K = reader.nextInt();

            PriorityQueue<Long> maxHeap = new PriorityQueue<>(Collections.reverseOrder());

            long value = (A * A) % P;

            for (int j = 0; j < N; j++) {
                if (maxHeap.size() < K) {
                    maxHeap.offer(value);
                } else if (value < maxHeap.peek()) {
                    maxHeap.poll();
                    maxHeap.offer(value);
                }
                value = (value * A) % P;
            }

            sb.append(maxHeap.peek()).append("\n");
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
