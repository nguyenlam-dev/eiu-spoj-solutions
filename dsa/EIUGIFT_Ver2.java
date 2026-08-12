import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.StringTokenizer;

class EIUGIFTS_Ver2 {
    static InputReader reader = new InputReader(System.in);
    static StringBuilder stringBuilder = new StringBuilder();

    public static void main(String[] args) {
        int nItems = reader.nextInt();
        long money = reader.nextLong();
        List<Long> itemsPrice = createListAndSort(nItems);

        long bestTotal = -1;
        long minGap    = Integer.MAX_VALUE;
        int limit      = nItems - 1;
        for (int i = 0; i < limit; i++) {
            for (int j = i + 1; j < nItems; j++) {
                long total = itemsPrice.get(i) + itemsPrice.get(j);
                long gap   = itemsPrice.get(j) - itemsPrice.get(i);
                if (total > money) {
                    break;
                } else if (total > bestTotal || ((total == bestTotal) && (minGap > gap))) {
                    bestTotal = total;
                    minGap = gap;
                }
            }
        }
        if (bestTotal == -1) {
            stringBuilder.append("-1");
        } else {
            stringBuilder.append(bestTotal);
        }

        System.out.println(stringBuilder);
    }

    static List<Long> createListAndSort(int nIntegers) {
        List<Long> aList = new ArrayList<>();
        for (int i = 0; i < nIntegers; i++) {
            aList.add(reader.nextLong());
        }
        Collections.sort(aList);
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
