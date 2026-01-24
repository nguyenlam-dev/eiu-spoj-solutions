import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.StringTokenizer;

public class EIUBKACCOUNT {
   static InputReader reader = new InputReader(System.in);
   static StringBuilder sb = new StringBuilder();

   public static void main(String[] args) {
      int numberOfAccounts = reader.nextInt();
      int numberOfTransactions = reader.nextInt();
      int transactionInterval = reader.nextInt();

      List<Account> accounts = inputAccounts(numberOfAccounts);

      long[] transactions = inputTransactions(numberOfTransactions);

      PriorityQueue<Account> priorityQueue = new PriorityQueue<>();
      addAccountsIntoPriorityQueue(accounts, priorityQueue);

      handleAllTransactions(priorityQueue, transactions, transactionInterval);

      accounts.sort(ACCOUNTS_COMPARATOR_TO_PRINT);

      output(accounts);
   }

   static List<Account> inputAccounts(int numberOfAccounts) {
      List<Account> accounts = new ArrayList<>();
      for (int order = 1; order <= numberOfAccounts; order++) {
         int id = order;
         accounts.add(new Account(id));
      }
      return accounts;
   }

   static long[] inputTransactions(int length) {
      long[] transactions = new long[length];
      for (int i = 0; i < transactions.length; i++) {
         transactions[i] = reader.nextLong();
      }
      return transactions;
   }

   static void addAccountsIntoPriorityQueue(List<Account> accounts,
         PriorityQueue<Account> priorityQueue) {
      for (Account account : accounts) {
         priorityQueue.add(account);
      }
   }

   static void handleAllTransactions(PriorityQueue<Account> priorityQueue, long[] transactions,
         int transactionInterval) {
      int currentTime = 0;
      Queue<Account> coolDownQueue = new ArrayDeque<>();
      for (long transaction : transactions) {

         while (!coolDownQueue.isEmpty()) {
            Account account = coolDownQueue.peek();
            if (account.getLastUsed() + transactionInterval < currentTime) {
               coolDownQueue.poll();
               priorityQueue.add(account);
            } else {
               break;
            }
         }

         Account selectedAccount = priorityQueue.poll();
         selectedAccount.makeATransaction(transaction, currentTime);
         coolDownQueue.offer(selectedAccount);

         currentTime++;
      }
   }

   static final Comparator<Account> ACCOUNTS_COMPARATOR_TO_PRINT = (a1, a2) -> {
      int compare = Long.compare(a2.getBalance(), a1.getBalance());
      if (compare == 0) {
         compare = a1.getId() - a2.getId();
      }
      return compare;
   };

   static void output(List<Account> accounts) {
      for (Account account : accounts) {
         sb.append(account.toString()).append("\n");
      }
      System.out.println(sb);
   }

   static class Account implements Comparable<Account> {
      private int id;
      private long balance = 0;
      private int numberOfTransactions = 0;
      private int lastUsed = -100000000;

      public Account(int id) {
         this.id = id;
      }

      @Override
      public int compareTo(Account otherAccount) {
         int compare = Long.compare(balance, otherAccount.getBalance());
         if (compare == 0) {
            compare = numberOfTransactions - otherAccount.numberOfTransactions;
         }
         if (compare == 0) {
            compare = id - otherAccount.id;
         }
         return compare;
      }

      public void makeATransaction(long money, int currentTime) {
         balance += money;
         numberOfTransactions++;
         lastUsed = currentTime;
      }

      @Override
      public String toString() {
         return id + " " + balance;
      }

      public int getId() {
         return id;
      }

      public void setId(int id) {
         this.id = id;
      }

      public int getNumberOfTransactions() {
         return numberOfTransactions;
      }

      public void setNumberOfTransactions(int numberOfTransactions) {
         this.numberOfTransactions = numberOfTransactions;
      }

      public long getBalance() {
         return balance;
      }

      public void setBalance(long balance) {
         this.balance = balance;
      }

      public int getLastUsed() {
         return lastUsed;
      }

      public void setLastUsed(int time) {
         this.lastUsed = time;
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
