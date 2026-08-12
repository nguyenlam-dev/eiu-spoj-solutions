import java.io.*;
import java.util.*;

public class EIERROR {
   static InputReader reader = new InputReader(System.in);
   static StringBuilder resultBuilder = new StringBuilder();

   public static void main(String[] args) {
      int numberOfProducts = reader.nextInt();
      int numberOfLastProducts = reader.nextInt();
      int topKRepair = reader.nextInt();
      double defectRate = reader.nextDouble();

      Map<Integer, Machine> machinesByCode = processInput(numberOfProducts, numberOfLastProducts, defectRate);

      List<Machine> machines = new ArrayList<>(machinesByCode.values());
      machines.sort(MACHINES_COMPARATOR);

      outputTopKMachines(machines, topKRepair);
   }

   static Map<Integer, Machine> processInput(int numberOfProducts, int numberOfLastProducts, double defectRate) {
      Map<Integer, Machine> machinesByCode = new HashMap<>();
      for (int i = 0; i < numberOfProducts; i++) {
         int code = reader.nextInt();
         String productStatus = reader.next();
         Machine machine = machinesByCode.computeIfAbsent(code,
               create -> new Machine(code, numberOfLastProducts, defectRate));
         machine.recordProductStatus(productStatus);
      }
      return machinesByCode;
   }

   static void outputTopKMachines(List<Machine> machines, int topKRepair) {
      appendTopKMachines(machines, topKRepair);
      print();
   }

   static void appendTopKMachines(List<Machine> machines, int topKRepair) {
      int count = 0;
      for (Machine machine : machines) {
         if (machine.getRepairTimes() > 0 && count < topKRepair) {
            resultBuilder.append(machine.getCode()).append(" ");
            count += 1;
         } else {
            return;
         }
      }
   }

   static void print() {
      System.out.println(resultBuilder);
   }

   static Comparator<Machine> MACHINES_COMPARATOR = (m1, m2) -> {
      int compare = m2.getRepairTimes() - m1.getRepairTimes();
      if (compare == 0) {
         compare = m1.getCode() - m2.getCode();
      }
      return compare;
   };

   static class Machine {
      private int code;
      private Queue<String> queue = new ArrayDeque<>();
      private int repairTimes = 0;
      private int numberOfLastProductsToCheck;
      private double acceptableDefectRate;

      public Machine(int code, int numberOfLastProductsToCheck, double acceptableDefectRate) {
         this.code = code;
         this.numberOfLastProductsToCheck = numberOfLastProductsToCheck;
         this.acceptableDefectRate = acceptableDefectRate;
      }

      public void recordProductStatus(String status) {
         addProductStatus(status);
         if (queue.size() == numberOfLastProductsToCheck) {
            repairIfDefectRateTooHigh();
         }
      }

      private void addProductStatus(String productStatus) {
         queue.offer(productStatus);
      }

      private void repairIfDefectRateTooHigh() {
         double numberOfFailProducts = countFailProducts();
         double currentDefectRate = numberOfFailProducts / numberOfLastProductsToCheck;

         if (isDefectRateAcceptable(currentDefectRate)) {
            removeOldestStatus();
         } else {
            fix();
         }
      }

      private double countFailProducts() {
         double numberOfFailProducts = 0;
         for (String string : queue) {
            if (string.equals("E")) {
               numberOfFailProducts++;
            }
         }
         return numberOfFailProducts;
      }

      private boolean isDefectRateAcceptable(double currentDefectRate) {
         return acceptableDefectRate >= currentDefectRate;
      }

      private void fix() {
         repairTimes += 1;
         queue.clear();
      }

      private void removeOldestStatus() {
         queue.poll();
      }

      public int getCode() {
         return code;
      }

      public int getRepairTimes() {
         return repairTimes;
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
