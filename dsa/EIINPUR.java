import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class EIINPUR {
   static InputReader reader = new InputReader(System.in);
   static StringBuilder resultBuilder = new StringBuilder();

   public static void main(String[] args) {
      int cost = reader.nextInt();
      int payPerMonth = reader.nextInt();
      int months = reader.nextInt();
      int kthMonth = reader.nextInt();

      double rate = findRate(cost, payPerMonth, months);
      System.out.println(rate);

      int remainingDebtAfterKMonths = calculateDebtAfterKMonths(cost, payPerMonth, kthMonth, rate);
      System.out.println(remainingDebtAfterKMonths);
   }

   static double calculateDebt(double cost, double payPerMonth, int months, double rate) {
      double debt = cost;
      for (int i = 0; i < months; i++) {
         debt *= (1 + rate);
         debt -= payPerMonth;
      }
      return debt;
   }

   static double findRate(double cost, double payPerMonth, int months) {
      double low = 0.0;
      double high = 1.0;

      while (high - low > 0.0000001) {
         double middle = (low + high) / 2;
         double remainingDebt = calculateDebt(cost, payPerMonth, months, middle);

         if (remainingDebt < 0) {
            low = middle;
         } else {
            high = middle;
         }
      }

      return (low + high) / 2;
   }

   static int calculateDebtAfterKMonths(double cost, double payPerMonth, int kMonths, double rate) {
      double debt = cost;
      for (int i = 0; i < kMonths; i++) {
         debt *= (1 + rate);
         debt -= payPerMonth;
      }
      return (int) Math.round(debt);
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
