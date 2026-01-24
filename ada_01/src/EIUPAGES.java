import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

class EIUPAGES {
    static InputReader reader = new InputReader(System.in);
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) {
        int pageNumberListed = reader.nextInt();
        int[] pages = new int[pageNumberListed];
        for (int i = 0; i < pages.length; i++) {
            pages[i] = reader.nextInt();
        }
        Arrays.sort(pages);

        pageProcessing(pages);
        System.out.println(sb);
    }

    static void pageProcessing(int[] pages) {
        int i = 0;
        for (; i < pages.length - 2; i++) {
            if (countConsecutivePage(i, pages) >= 3) {
                int consecutivePageNumber = (countConsecutivePage(i, pages) - 1);
                sb.append(pages[i] + "-" + pages[i + consecutivePageNumber] + " ");
                i += consecutivePageNumber;
            } else {
                sb.append(pages[i] + " ");
            }
        }
        for (; i < pages.length; i++) {
            sb.append(pages[i] + " ");
        }
    }

    static int countConsecutivePage(int checkingIndex, int[] pages) {
        int count = 1;
        for (int currentIndex = checkingIndex + 1; currentIndex < pages.length; currentIndex++) {
            if (pages[currentIndex] == (pages[checkingIndex] + (count))) {
                count += 1;
            } else {
                return count;
            }
        }
        return count;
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
