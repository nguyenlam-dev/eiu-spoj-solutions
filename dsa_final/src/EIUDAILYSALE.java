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

public class EIUDAILYSALE {
   static InputReader reader = new InputReader(System.in);
   static StringBuilder resultBuilder = new StringBuilder();

   public static void main(String[] args) {
      int numberOfTransactions = reader.nextInt();
      Map<Integer, Sale> salesByDate = inputTransactions(numberOfTransactions);
      List<Integer> dates = new ArrayList<>(salesByDate.keySet());
      dates.sort((d1, d2) -> d1 - d2);
      output(salesByDate, dates);
   }

   static Map<Integer, Sale> inputTransactions(int numberOfTransactions) {
      Map<Integer, Sale> salesByDate = new HashMap<>();
      for (int i = 0; i < numberOfTransactions; i++) {
         int date = reader.nextInt();
         int productCode = reader.nextInt();
         long quantity = reader.nextLong();
         long price = reader.nextLong();

         Sale sale = salesByDate.computeIfAbsent(date, create -> new Sale());
         sale.makeATransaction(quantity, price);

         salesByDate.put(date, sale);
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
         append(salesByDate, date);
      }
   }

   static void append(Map<Integer, Sale> salesByDate, int date) {
      if (salesByDate.containsKey(date)) {
         appendIfContain(salesByDate, date);
      } else {
         appendIfAbsent(date);
      }
   }

   static void appendIfContain(Map<Integer, Sale> salesByDate, int date) {
      Sale currentSale = salesByDate.get(date);
      resultBuilder.append(date).append(" ").append(currentSale.toString()).append("\n");
   }

   static void appendIfAbsent(int date) {
      resultBuilder.append(date).append(" ").append(0).append(" ").append(0).append("\n");
   }

   static class Sale {
      private long totalQuantity = 0, totalRevenue = 0;

      public void makeATransaction(long quantity, long price) {
         totalQuantity += quantity;
         totalRevenue += quantity * price;
      }

      public long getTotalQuantity() {
         return totalQuantity;
      }

      public long getTotalRevenue() {
         return totalRevenue;
      }

      @Override
      public String toString() {
         return totalQuantity + " " + totalRevenue;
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
