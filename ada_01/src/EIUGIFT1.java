import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.StringTokenizer;

class EIUGIFT1 {
    static InputReader reader = new InputReader(System.in);
    static StringBuilder stringBuilder = new StringBuilder();

    public static void main(String[] args) {
        int nGifts = reader.nextInt();
        int nWrappingPapers = reader.nextInt();
        List<Integer> giftsSize = createList(nGifts);
        List<Integer> wrappingPapersSize = createList(nWrappingPapers);
        System.out.println(countMaximumPossibleWrappedGifts(giftsSize, wrappingPapersSize));
    }

    static int countMaximumPossibleWrappedGifts(List<Integer> giftsSize, List<Integer> wrappingPapersSize) {
        Collections.sort(giftsSize);
        Collections.sort(wrappingPapersSize);
        int count = 0;
        int indexGift = 0;
        int indexWrappingPaper = 0;
        while (indexGift < giftsSize.size() && indexWrappingPaper < wrappingPapersSize.size()) {
            int giftSize = giftsSize.get(indexGift);
            int wrappingPaperSize = wrappingPapersSize.get(indexWrappingPaper);

            if (wrappingPaperSize < 2 * giftSize) {
                indexWrappingPaper++;
            } else if (wrappingPaperSize > 3 * giftSize) {
                indexGift++;
            } else {
                count++;
                indexGift++;
                indexWrappingPaper++;
            }
        }
        return count;
    }

    static List<Integer> createList(int nIntegers) {
        List<Integer> aList = new ArrayList<>();
        for (int i = 0; i < nIntegers; i++) {
            aList.add(reader.nextInt());
        }
        return aList;
    }

    static boolean isInRange(int giftSize, int wrapperPaperSize) {
        return (giftSize * 2 <= wrapperPaperSize) && (wrapperPaperSize <= giftSize * 3);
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
