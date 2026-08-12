import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class EIHPROFIT {
    static InputReader reader = new InputReader(System.in);
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) {
        int nProducts = reader.nextInt();
        int topK = reader.nextInt();
        List<Product> products = createProductList(nProducts);
        sortProductList(products);
        append(products, topK);
        System.out.println(sb);
    }

    static void append(List<Product> products, int topK) {
        int lastIndex = findLastIndexTopKProfit(products, topK);
        for (int i = 0; i < lastIndex; i++) {
            Product product = products.get(i);
            appendSample(product);
        }
    }

    static void appendSample(Product product) {
        sb.append(product.identity).append(" ").append(product.name).append(" ").append(product.profit).append("\n");
    }

    static int findLastIndexTopKProfit(List<Product> products, int topK) {
        int count = 0;
        int index = 0;
        int nProducts = products.size();

        while (index < nProducts) {
            long currentProfit = products.get(index).profit;
            int groupSize = 0;

            while (index + groupSize < nProducts && (long) products.get(index + groupSize).profit == currentProfit) {
                groupSize++;
            }

            count += groupSize;

            if (count >= topK) {
                return index + groupSize;
            }

            index += groupSize;
        }

        return nProducts;
    }

    static void sortProductList(List<Product> products) {
        products.sort((p1, p2) -> {
            int compare = Long.compare(p2.profit, p1.profit);
            if (compare == 0) {
                compare = p1.identity - p2.identity;
            }
            return compare;
        });
    }

    static List<Product> createProductList(int nProducts) {
        List<Product> products = new ArrayList<>();
        for (int i = 0; i < nProducts; i++) {
            int identity = reader.nextInt();
            String name = reader.next();
            int price = reader.nextInt();
            int cost = reader.nextInt();
            int quantity = reader.nextInt();
            products.add(new Product(identity, name, price, cost, quantity));
        }
        return products;
    }

    static class Product {
        int identity;
        String name;
        int price;
        int cost;
        int quantity;
        long profit;

        public Product(int identity, String name, int price, int cost, int quantity) {
            this.identity = identity;
            this.name = name;
            this.price = price;
            this.cost = cost;
            this.quantity = quantity;
            profit = (long) (price - cost) * quantity;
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
    }

}
