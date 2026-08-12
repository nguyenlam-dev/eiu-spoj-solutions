import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;

class EIPAIR {
    static InputReader reader = new InputReader(System.in);
    static StringBuilder stringBuilder = new StringBuilder();

    public static void main(String[] args) {
        int nTestCases = reader.nextInt();
        for (int i = 0; i < nTestCases; i++) {
            int nGifts = reader.nextInt();
            List<Integer> priceGifts = createList(nGifts);
            stringBuilder.append(calculateWaysToChooseGifts(priceGifts) + "\n");
        }
        System.out.println(stringBuilder);
    }

    static long calculateWaysToChooseGifts(List<Integer> priceGifts) {
        long count = 0;
        Map<Integer, Long> occurTimes = countOccurTimesOfGiftPrices(priceGifts);
        for (long value : occurTimes.values()) {
            if (value > 1) {
                count += findCombination(value);
            }
        }
        return count;
    }

    static long findCombination(long value) {
        return value * (value - 1) / 2;
    }

    static HashMap<Integer, Long> countOccurTimesOfGiftPrices(List<Integer> priceGifts) {
        HashMap<Integer, Long> map = new HashMap<>();
        for (int price : priceGifts) {
            map.put(price, map.getOrDefault(price, (long) 0) + 1);
        }
        return map;
    }

    static List<Integer> createList(int nIntegers) {
        List<Integer> aList = new ArrayList<>();
        for (int i = 0; i < nIntegers; i++) {
            aList.add(reader.nextInt());
        }
        return aList;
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
