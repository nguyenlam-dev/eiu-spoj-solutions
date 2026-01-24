import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class EIHCON {
   static InputReader reader = new InputReader(System.in);
   static StringBuilder sb = new StringBuilder();

   public static void main(String[] args) {
      int numberOfVertices = reader.nextInt();
      int numberOfEdges = reader.nextInt();
      int numberOfQueries = reader.nextInt();

      Vertex[] directedGraph = new Vertex[numberOfVertices + 1];
      for (int i = 1; i <= numberOfVertices; i++) {
         directedGraph[i] = new Vertex(i);
      }

      for (int i = 0; i < numberOfEdges; i++) {
         int toVertex = reader.nextInt();
         int fromVertex = reader.nextInt();

         directedGraph[fromVertex].adjacentVertex.add(directedGraph[toVertex]);
      }

      for (int i = 0; i < numberOfQueries; i++) {
         int fromVertex = reader.nextInt();
         int toVertex = reader.nextInt();

         if (directedGraph[fromVertex].adjacentVertex.contains(directedGraph[toVertex])) {
            sb.append("Y\n");
         } else {
            boolean flag = false;
            for (Vertex vertex : directedGraph[fromVertex].adjacentVertex) {
               if (vertex.adjacentVertex.contains(directedGraph[toVertex])) {
                  flag = true;
                  break;
               }
            }

            if (flag) {
               sb.append("Y\n");
            } else {
               sb.append("N\n");
            }
         }
      }

      System.out.print(sb);
   }

   static class Vertex {
      int id;
      List<Vertex> adjacentVertex = new ArrayList<>();

      public Vertex(int id) {
         this.id = id;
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
