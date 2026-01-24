import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class EIFACEBOOK {
   static InputReader reader = new InputReader(System.in);
   static StringBuilder sb = new StringBuilder();

   public static void main(String[] args) {
      int numberOfPeople = reader.nextInt();
      int numberOfRelationships = reader.nextInt();
      Person[] graph = new Person[numberOfPeople + 1];

      for (int i = 1; i <= numberOfPeople; i++) {
         String gender = reader.next();
         graph[i] = new Person(i, gender);
      }

      for (int i = 0; i < numberOfRelationships; i++) {
         int fromPerson = reader.nextInt();
         int toPerson = reader.nextInt();

         if (!graph[fromPerson].adjacentVertex.contains(graph[toPerson])) {
            graph[fromPerson].adjacentVertex.add(graph[toPerson]);
            graph[toPerson].adjacentVertex.add(graph[fromPerson]);
         }
      }

      for (int i = 1; i <= numberOfPeople; i++) {
         int countOppositeGender = 0;
         for (Person person : graph[i].adjacentVertex) {
            if (!graph[i].gender.equals(person.gender)) {
               countOppositeGender += 1;
            }
         }
         sb.append(countOppositeGender).append(" ");
      }

      System.out.println(sb);
   }

   static class Person {
      int id;
      String gender;
      List<Person> adjacentVertex = new ArrayList<>();

      public Person(int id, String gender) {
         this.id = id;
         this.gender = gender;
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
