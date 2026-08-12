import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class EICONP1 {
   static InputReader reader = new InputReader(System.in);
   static StringBuilder sb = new StringBuilder();

   public static void main(String[] args) {
      int numberOfVertices = reader.nextInt();
      int numberOfEdges = reader.nextInt();

      Vertex[] undirectedGraph = new Vertex[numberOfVertices];

      for (int i = 0; i < numberOfVertices; i++) {
         undirectedGraph[i] = new Vertex(i);
      }

      for (int i = 0; i < numberOfEdges; i++) {
         int fromVertex = reader.nextInt();
         int toVertex = reader.nextInt();

         if (!undirectedGraph[fromVertex].adjacentVertex.contains(undirectedGraph[toVertex])) {
            undirectedGraph[fromVertex].adjacentVertex.add(undirectedGraph[toVertex]);
            undirectedGraph[toVertex].adjacentVertex.add(undirectedGraph[fromVertex]);
         }
      }

      for (Vertex v : undirectedGraph) {
         v.sortAdjacentVertices();
      }

      for (Vertex vertex : undirectedGraph) {
         if (!vertex.visited) {
            count = 0;
            depthFirstSearch(vertex);
            sb.append(vertex.id).append(" ").append(count).append("\n");
         }
      }
      System.out.print(sb);
   }

   static int count = 0;

   static void depthFirstSearch(Vertex v) {
      v.visited = true;
      count += 1;
      for (Vertex vertex : v.adjacentVertex) {
         if (!vertex.visited) {
            depthFirstSearch(vertex);
         }
      }
   }

   static class Vertex {
      int id;
      List<Vertex> adjacentVertex = new ArrayList<>();
      boolean visited = false;

      public Vertex(int id) {
         this.id = id;
      }

      public void sortAdjacentVertices() {
         adjacentVertex.sort((v1, v2) -> v1.id - v2.id);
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
