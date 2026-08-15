import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.StringTokenizer;

class EIUGIFTS_VER2 {
    static InputReader reader = new InputReader(System.in);
    static StringBuilder stringBuilder = new StringBuilder();

    public static void main(String[] args) {
        int nItems = reader.nextInt();
        int money = reader.nextInt();
        List<Integer> itemsPrice = createListAndSort(nItems);

        int left = 0, right = itemsPrice.size() - 1;
        int bestTotal = -1;
        int minGap = Integer.MAX_VALUE;

        while (left < right) {
            int firstGiftPrice = itemsPrice.get(left);
            int secondGiftPrice = itemsPrice.get(right);
            int total = firstGiftPrice + secondGiftPrice;

            if (total > money) {
                right--;
            } else {
                int gap = secondGiftPrice - firstGiftPrice;
                if (total > bestTotal || (total == bestTotal && gap < minGap)) {
                    bestTotal = total;
                    minGap = gap;
                }
                left++;
            }
        }

        if (bestTotal == -1) {
            stringBuilder.append("-1 -1");
        } else {
            stringBuilder.append(bestTotal).append(" ").append(minGap);
        }

        System.out.println(stringBuilder);
    }

    static List<Integer> createListAndSort(int nIntegers) {
        List<Integer> aList = new ArrayList<>();
        for (int i = 0; i < nIntegers; i++) {
            aList.add(reader.nextInt());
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
