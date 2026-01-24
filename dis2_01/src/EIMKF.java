import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class EIMKF {
   static InputReader reader = new InputReader(System.in);
   static StringBuilder sb = new StringBuilder();

   public static void main(String[] args) {
      int numberOfVertices = reader.nextInt();
      int numberOfEdges = reader.nextInt();
      Vertex[] graph = new Vertex[numberOfVertices];

      for (int i = 0; i < graph.length; i++) {
         graph[i] = new Vertex(i);
      }

      for (int i = 0; i < numberOfEdges; i++) {
         int fromVertex = reader.nextInt();
         int toVertex = reader.nextInt();

         graph[fromVertex].adjacentVertex.add(graph[toVertex]);
         graph[toVertex].adjacentVertex.add(graph[fromVertex]);
      }

      for (Vertex vertex : graph) {
         vertex.sortAdjacentVertices();
         sb.append(vertex.toString()).append("\n");
      }

      System.out.println(sb);
   }

   static class Vertex {
      int id;
      List<Vertex> adjacentVertex = new ArrayList<>();

      public Vertex(int id) {
         this.id = id;
      }

      void sortAdjacentVertices() {
         adjacentVertex.sort((a1, a2) -> a1.id - a2.id);
      }

      @Override
      public String toString() {
         StringBuilder string = new StringBuilder();
         string.append(id).append(" ").append(adjacentVertex.size()).append(" ");
         for (Vertex vertex : adjacentVertex) {
            string.append(vertex.id).append(" ");
         }
         return string.toString();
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
