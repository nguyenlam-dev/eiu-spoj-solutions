import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class EIUINV {
    static InputReader reader = new InputReader(System.in);
    static StringBuilder sb = new StringBuilder();
    static final int NUMBER_OF_MONTHS = 12;

    public static void main(String[] args) {
        double maturity = reader.nextDouble();
        long[] deposits = new long[NUMBER_OF_MONTHS];
        for (int i = 0; i < NUMBER_OF_MONTHS; i++) {
            deposits[i] = reader.nextLong();
        }
        System.out.printf("%.7f", binarySearch(deposits, maturity));
    }

    static double calculateMaturity(long[] deposits, double taxRate) {
        double sum = 0;
        for (int i = 0; i < deposits.length; i++) {
            sum += deposits[i] * Math.pow(1 + taxRate, 11 - i);
        }
        return sum;
    }

    static double binarySearch(long[] deposits, double maturity) {
        double low = 0;
        double high = 1;
        double middle = 0;
        while ((high - low) > 0.00000001) {
            middle = (high + low) / 2;
            double tempMaturity = calculateMaturity(deposits, middle);
            if (tempMaturity < maturity) {
                low = middle;
            } else {
                high = middle;
            }
        }
        return middle;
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
