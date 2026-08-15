import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

class EIULOGFILE_BINARYSEARCH {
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
        for (int i = 0; i < logFiles.length; i++) {
            long index = binarySearch(logFiles, 0, logFiles.length, logFiles[i] + TEN_MINUTES);
            if (index >= 0) {
                count += (index - i);
            } else {
                index = ~index;
                count += (index - i - 1);
            }
        }
        System.out.println(count);
    }

    static long binarySearch(long[] a, int fromIndex, int toIndex,
            long key) {
        int low = fromIndex;
        int high = toIndex - 1;

        while (low <= high) {
            int mid = (low + high) >>> 1;
            long midVal = a[mid];

            if (midVal < key)
                low = mid + 1;
            else if (midVal > key)
                high = mid - 1;
            else
                return mid;
        }
        return -(low + 1);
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
