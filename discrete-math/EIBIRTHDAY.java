import java.io.*;
import java.util.*;

public class EIBIRTHDAY {
   static InputReader reader = new InputReader(System.in);
   static StringBuilder sb = new StringBuilder();

   public static void main(String[] args) {
      int numberOfPeople = reader.nextInt(); // Vertices
      int numberOfRelationships = reader.nextInt(); // Edges
      int currentDate = reader.nextInt();
      int nextKDays = reader.nextInt();

      Vertex[] vertices = createGraph(numberOfPeople, currentDate, nextKDays);
      connectEdges(numberOfRelationships, vertices);

      for (Vertex vertex : vertices) {
         sb.append(vertex.calculateHasBirthdayPeople()).append(" ");
      }

      System.out.print(sb);
   }

   static Vertex[] createGraph(int numberOfVertices, int currentDate, int nextKDays) {
      Vertex[] graph = new Vertex[numberOfVertices];
      for (int i = 0; i < numberOfVertices; i++) {
         int birthday = reader.nextInt();
         Vertex vertex = new Vertex(i, birthday);
         vertex.hasBirthday = checkBirthday(currentDate, nextKDays, birthday);
         graph[i] = vertex;
      }
      return graph;
   }

   static void connectEdges(int numberOfEdges, Vertex[] vertices) {
      for (int i = 0; i < numberOfEdges; i++) {
         int fromVertex = reader.nextInt();
         int toVertex = reader.nextInt();

         Vertex firstVertex = vertices[fromVertex];
         Vertex secondVertex = vertices[toVertex];

         if (!firstVertex.adjacentVertices.contains(secondVertex)) {
            firstVertex.addAdjacentVertex(secondVertex);
            secondVertex.addAdjacentVertex(firstVertex);
         }
      }
   }

   static boolean checkBirthday(int currentDate, int nextKDays, int birthday) {
      // Trường hợp chưa sang năm
      if ((currentDate + nextKDays <= 365) && (currentDate <= birthday) && (birthday <= currentDate + nextKDays)) {
         return true;
      }

      // Trường hợp sang năm (dùng % trong trường hợp nextKDays > 365)
      if ((currentDate + nextKDays > 365) && ((currentDate <= birthday) || birthday <= ((currentDate + nextKDays) % 365))) {
         return true;
      }
      return false;
   }

   static class Vertex {
      int id;
      int birthday;
      boolean hasBirthday = false;
      List<Vertex> adjacentVertices = new ArrayList<>();

      public Vertex(int id, int birthday) {
         this.id = id;
         this.birthday = birthday;
      }

      public void addAdjacentVertex(Vertex vertex) {
         adjacentVertices.add(vertex);
      }

      public int calculateHasBirthdayPeople() {
         int numberOfPeople = 0;
         for (Vertex vertex : adjacentVertices) {
            if (vertex.hasBirthday) {
               numberOfPeople++;
            }
         }
         return numberOfPeople;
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
