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

class EISTOCK {
    static InputReader reader = new InputReader(System.in);
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) {
        Map<Integer, Product> productsByCode = new HashMap<>();
        int numberOfTransactions = reader.nextInt();
        handleAllTransactions(productsByCode, numberOfTransactions);
        output(productsByCode);
    }

    static void handleAllTransactions(Map<Integer, Product> productsByCode, int numberOfTransactions) {
        for (int i = 0; i < numberOfTransactions; i++) {
            String transactionType = reader.next();
            int productCode = reader.nextInt();
            long quantity = reader.nextLong();
            long price = reader.nextLong();
            processSingleTransaction(transactionType, productCode, quantity, price, productsByCode);
        }
    }

    static void processSingleTransaction(String transactionType, int productCode, long quantity, long price,
            Map<Integer, Product> productsByCode) {
        Product product = productsByCode.computeIfAbsent(productCode, initializeWith -> new Product());
        if (transactionType.equals("+")) {
            product.executeImportTransaction(quantity, price);
        } else {
            product.executeExportTransaction(quantity, price);
        }
    }

    static void output(Map<Integer, Product> productsByCode) {
        List<Integer> codes = new ArrayList<>(productsByCode.keySet());
        codes.sort((c1, c2) -> Integer.compare(c1, c2));

        for (Integer code : codes) {
            Product product = productsByCode.get(code);
            if (product.getTotalImportValue() > 0 || product.getTotalExportValue() > 0) {
                sb.append(code).append(' ').append(product.toString()).append('\n');
            }
        }

        System.out.println(sb);
    }

    static class Product {
        private long quantity = 0;
        private long totalImportValue = 0;
        private long totalExportValue = 0;

        public void executeImportTransaction(long quantity, long price) {
            this.quantity += quantity;
            totalImportValue += quantity * price;
        }

        public void executeExportTransaction(long quantity, long price) {
            if (this.quantity - quantity >= 0) {
                this.quantity -= quantity;
                totalExportValue += quantity * price;
            }
        }

        public long getTotalImportValue() {
            return totalImportValue;
        }

        public long getTotalExportValue() {
            return totalExportValue;
        }

        @Override
        public String toString() {
            return totalImportValue + " " + totalExportValue;
        }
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
