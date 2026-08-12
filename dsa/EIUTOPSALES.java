import java.io.*;
import java.util.*;

public class EIUTOPSALES {
   static InputReader reader = new InputReader(System.in);
   static StringBuilder resultBuilder = new StringBuilder();

   public static void main(String[] args) {
      int numberOfTransactions = reader.nextInt();
      Map<Integer, Sale> salesByDate = inputTransactions(numberOfTransactions);

      List<Integer> dates = new ArrayList<>(salesByDate.keySet());
      dates.sort(Integer::compare);

      output(salesByDate, dates);
   }

   static Map<Integer, Sale> inputTransactions(int numberOfTransactions) {
      Map<Integer, Sale> salesByDate = new HashMap<>();
      for (int i = 0; i < numberOfTransactions; i++) {
         int date = reader.nextInt();
         int productCode = reader.nextInt();
         long quantity = reader.nextLong();
         long price = reader.nextLong();

         Sale sale = salesByDate.computeIfAbsent(date, d -> new Sale());
         sale.makeATransaction(productCode, quantity, price);
      }
      return salesByDate;
   }

   static void output(Map<Integer, Sale> salesByDate, List<Integer> dates) {
      appendSaleDates(salesByDate, dates);
      System.out.println(resultBuilder);
   }

   static void appendSaleDates(Map<Integer, Sale> salesByDate, List<Integer> dates) {
      int start = dates.get(0);
      int end = dates.get(dates.size() - 1);
      for (int date = start; date <= end; date++) {
         Sale sale = salesByDate.computeIfAbsent(date, d -> new Sale());
         sale.appendHighestRevenue(date);
      }
   }

   static class Sale {
      Map<Integer, Product> productMap = new HashMap<>();

      public void makeATransaction(int productCode, long quantity, long price) {
         Product product = productMap.computeIfAbsent(productCode, Product::new);
         product.addRevenue(quantity, price);
      }

      public void appendHighestRevenue(int date) {
         if (!productMap.isEmpty()) {
            List<Product> products = new ArrayList<>(productMap.values());
            products.sort(PRODUCTS_COMPARATOR);
            appendTopProducts(date, products);
         } else {
            appendIfEmpty(date);
         }
      }

      private void appendTopProducts(int date, List<Product> products) {
         Product topProduct = products.get(0);
         appendProduct(date, topProduct);
         for (int i = 1; i < products.size(); i++) {
            if (products.get(i).getTotalRevenue() == topProduct.getTotalRevenue()) {
               appendProduct(date, products.get(i));
            }
         }
      }

      private void appendIfEmpty(int date) {
         resultBuilder.append(date).append(" 0 0\n");
      }

      private void appendProduct(int date, Product product) {
         resultBuilder.append(date).append(" ").append(product).append("\n");
      }

      Comparator<Product> PRODUCTS_COMPARATOR = (p1, p2) -> {
         int compare = Long.compare(p2.getTotalRevenue(), p1.getTotalRevenue());
         if (compare == 0) {
            compare = Integer.compare(p1.getProductCode(), p2.getProductCode());
         }
         return compare;
      };
   }

   static class Product {
      private final int productCode;
      private long totalRevenue;

      public Product(int productCode) {
         this.productCode = productCode;
      }

      public void addRevenue(long quantity, long price) {
         totalRevenue += quantity * price;
      }

      public int getProductCode() {
         return productCode;
      }

      public long getTotalRevenue() {
         return totalRevenue;
      }

      @Override
      public String toString() {
         return productCode + " " + totalRevenue;
      }
   }

   static class InputReader {
      StringTokenizer tokenizer;
      BufferedReader reader;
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
            } catch (IOException ignored) {
            }
         }
         return tokenizer.nextToken();
      }

      public int nextInt() {
         return Integer.parseInt(next());
      }

      public long nextLong() {
         return Long.parseLong(next());
      }

      public double nextDouble() {
         return Double.parseDouble(next());
      }
   }
}
