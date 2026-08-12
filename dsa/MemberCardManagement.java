import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

public class MemberCardManagement {
   static InputReader reader = new InputReader(System.in);
   static StringBuilder resultBuilder = new StringBuilder();

   public static void main(String[] args) {
      int numberOfTransactions = reader.nextInt();
      Map<Integer, Customer> customersByID = new HashMap<>();
      for (int i = 0; i < numberOfTransactions; i++) {
         int ID = reader.nextInt();
         int date = reader.nextInt();
         double netCost = reader.nextDouble();

         Customer customer = customersByID.computeIfAbsent(ID, create -> new Customer());
         customer.makeATransaction(netCost);
      }

      double totalSavingOfCustomers = getCustomerSavings(customersByID);

      System.out.println(Math.round(totalSavingOfCustomers));
   }

   static double getCustomerSavings(Map<Integer, Customer> customersByID) {
      double totalSavingOfCustomers = 0;
      for (Customer customer : customersByID.values()) {
         totalSavingOfCustomers += customer.getTotalSaving();
      }
      return totalSavingOfCustomers;
   }

   static class Customer {
      private long[] spendingLevel = { 5_000_000, 10_000_000, 20_000_000, 50_000_000, 100_000_000, 200_000_000,
            300_000_000,
            500_000_000, Long.MAX_VALUE };
      private double[] rateLevel = { 0, 0.05, 0.1, 0.12, 0.15, 0.17, 0.2, 0.22, 0.25 };
      private double totalSpending = 0;
      private double totalSaving = 0;

      public void makeATransaction(double netCost) {
         double rate = getCurrentRate();
         double grossCost = netCost / (1 - rate);
         totalSpending += grossCost;
         totalSaving += (grossCost - netCost);
      }

      private double getCurrentRate() {
         for (int i = 0; i < spendingLevel.length; i++) {
            if (totalSpending < spendingLevel[i]) {
               return rateLevel[i];
            }
         }
         return rateLevel[rateLevel.length - 1];
      }

      public double getTotalSaving() {
         return totalSaving;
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
