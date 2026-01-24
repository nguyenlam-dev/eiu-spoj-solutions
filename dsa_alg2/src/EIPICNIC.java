import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class EIPICNIC {
    static InputReader reader = new InputReader(System.in);
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) {
        int nGroups = reader.nextInt();
        int[] friendGroups = new int[nGroups];
        for (int i = 0; i < friendGroups.length; i++) {
            friendGroups[i] = reader.nextInt();
        }

        int ones = countGroup(1, friendGroups);
        int twos = countGroup(2, friendGroups);
        int threes = countGroup(3, friendGroups);
        int fours = countGroup(4, friendGroups);

        sb.append(countCar(ones, twos, threes, fours));
        System.out.println(sb);
    }

    static int countCar(int ones, int twos, int threes, int fours) {
        int cars = fours;

        int minOneThree = Math.min(ones, threes);
        cars += minOneThree;
        ones -= minOneThree;
        threes -= minOneThree;

        cars += threes;

        cars += twos / 2;
        twos %= 2;

        if (twos == 1) {
            cars += 1;
            ones -= Math.min(2, ones);
        }

        if (ones > 0) {
            cars += ones / 4;
            if (ones % 4 != 0) {
                cars += 1;
            }
        }
        return cars;
    }

    static int countGroup(int number, int[] friendGroups) {
        int count = 0;
        for (int group : friendGroups) {
            if (number == group) {
                count += 1;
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
