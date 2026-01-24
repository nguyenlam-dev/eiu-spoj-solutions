import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.StringTokenizer;

class EISTOCK2 {
    static InputReader reader = new InputReader(System.in);
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) {
        int numberOfTransactions = reader.nextInt();
        Queue<Integer> oldestItemQueue = new ArrayDeque<>();
        Map<Integer, Product> productsByCode = new HashMap<>();

        int tempCode = -1;
        for (int i = 0; i < numberOfTransactions; i++) {
            String transactionType = reader.next();
            int code = reader.nextInt();
            long quantity = reader.nextLong();
            double price = reader.nextDouble();
            int timeOfTransaction = reader.nextInt();

            if ((tempCode != code)) {
                oldestItemQueue.add(timeOfTransaction);
                tempCode = code;
            }

            executeSingleTransaction(productsByCode, transactionType, code, quantity, price);
        }

        Set<Product> products = new HashSet<>(productsByCode.values());
        calculateAllAverages(products);

        output(productsByCode, oldestItemQueue);
    }

    static void calculateAllAverages(Set<Product> products) {
        for (Product product : products) {
            product.calculateAverage();
        }
    }

    static void executeSingleTransaction(Map<Integer, Product> productsByCode, String transactionType, int code,
            long quantity, double price) {
        Product currentProduct = productsByCode.computeIfAbsent(code, createWith -> new Product());
        if (transactionType.equals("+")) {
            currentProduct.importTransaction(price, quantity);
        } else {
            currentProduct.exportTransaction(price, quantity);
        }
    }

    static class Product {
        Map<Double, Long> countingByPrice = new HashMap<>();
        double currentPrice = 0;
        double average = 0;
        long totalQuantity = 0;

        void importTransaction(double price, long quantity) {
            totalQuantity += quantity;
            currentPrice = price;
            long currentQuantity = countingByPrice.computeIfAbsent(price, initialize -> 0L);
            currentQuantity += quantity;
            countingByPrice.put(price, currentQuantity);
        }

        void exportTransaction(double price, long quantity) {
            long currentQuantity = countingByPrice.getOrDefault(currentPrice, 0L);
            if (currentQuantity < quantity) {
                quantity = currentQuantity;
            }
            currentQuantity -= quantity;
            countingByPrice.put(currentPrice, currentQuantity);
            totalQuantity -= quantity;

        }

        void calculateAverage() {
            double totalPrices = 0;
            Set<Double> prices = new HashSet<>(countingByPrice.keySet());
            for (Double price : prices) {
                long quantity = countingByPrice.get(price);
                totalPrices += (price * quantity);
            }

            average = totalQuantity == 0 ? 0 : totalPrices / totalQuantity;
        }
    }

    static void output(Map<Integer, Product> productsByCode, Queue<Integer> oldestItemQueue) {
        Set<Integer> codes = new HashSet<>(productsByCode.keySet());

        for (Integer code : codes) {
            Product product = productsByCode.get(code);
            sb.append(code).append(" ").append(product.totalQuantity).append(" ").append((long) product.average)
                    .append(" ").append(oldestItemQueue.poll()).append("\n");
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
