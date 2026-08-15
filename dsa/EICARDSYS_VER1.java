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

class EICARDSYS_VER1 {
    static InputReader reader = new InputReader(System.in);
    static StringBuilder sb = new StringBuilder();

    static final long[] THRESHOLD = { 0, 1_000_000, 20_000_000, 50_000_000, 200_000_000, Long.MAX_VALUE };
    static final double[] DISCOUNT_RATE = { 0, 0.02, 0.03, 0.05, 0.07 };

    public static void main(String[] args) throws IOException {
        int numberOfTransactions = reader.nextInt();
        Map<String, Customer> customersById = createCustomersById(numberOfTransactions);
        List<Customer> customers = new ArrayList<>(customersById.values());
        double totalAmount = calculateTotalAmount(customers);
        System.out.println(totalAmount);
    }

    static double calculateTotalAmount(List<Customer> customers) {
        double totalAmount = 0;

        for (Customer customer : customers) {
            totalAmount += customer.totalDiscount;
        }

        return totalAmount;
    }

    static class Customer {
        double totalAmount = 0;
        int currentIndex = 0;
        double totalDiscount = 0;

        public Customer() {
        }

        public void addTransactionAndCalculateDiscount(double price) {
            while (totalAmount >= THRESHOLD[currentIndex + 1]) {
                currentIndex += 1;
            }

            double discount = price * DISCOUNT_RATE[currentIndex];
            totalAmount += price;
            totalDiscount += discount;
        }
    }

    static HashMap<String, Customer> createCustomersById(int numberOfTransactions) {
        HashMap<String, Customer> customersById = new HashMap<>();

        for (int i = 0; i < numberOfTransactions; i++) {
            String customerId = reader.next();
            double price = reader.nextDouble();
            Customer currentCustomer = customersById.computeIfAbsent(customerId, id -> new Customer());
            currentCustomer.addTransactionAndCalculateDiscount(price);
        }

        return customersById;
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
