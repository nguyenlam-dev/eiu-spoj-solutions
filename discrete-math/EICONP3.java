import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class EICONP3 {
   static InputReader reader = new InputReader(System.in);
   static StringBuilder sb = new StringBuilder();

   public static void main(String[] args) {
      int numberOfVertices = reader.nextInt();
      int numberOfEdges = reader.nextInt();

      Vertex[] undirectedGraph = createVertices(numberOfVertices);
      connectEdges(numberOfEdges, undirectedGraph);
      sortAdjacentVerticesOfEachVertex(undirectedGraph);

      for (Vertex vertex : undirectedGraph) {
         if (!vertex.visited) {
            countVertices = 0;
            countDegrees = 0;
            depthFirstSearch(vertex);
            int numberOfComponentEdges = countDegrees / 2; // Total Degree of V (All v belongs to V) = Total Edges x 2
                                                           // --> Total Edges = Total Degree of V / 2;
            sb.append(vertex.id).append(" ").append(countVertices).append(" ").append(numberOfComponentEdges)
                  .append("\n");
         }
      }
      System.out.print(sb);
   }

   static int countDegrees = 0;
   static int countVertices = 0;

   static void depthFirstSearch(Vertex v) {
      v.visited = true;
      countDegrees += v.adjacentVertex.size(); // Degree of v, which number of edges connected to the v.
      countVertices += 1;
      for (Vertex vertex : v.adjacentVertex) {
         if (!vertex.visited) {
            depthFirstSearch(vertex);
         }
      }
   }

   static Vertex[] createVertices(int numberOfVertices) {
      Vertex[] graph = new Vertex[numberOfVertices];
      for (int i = 0; i < numberOfVertices; i++) {
         graph[i] = new Vertex(i);
      }
      return graph;
   }

   static void connectEdges(int numberOfEdges, Vertex[] undirectedGraph) {
      for (int i = 0; i < numberOfEdges; i++) {
         int fromVertex = reader.nextInt();
         int toVertex = reader.nextInt();

         undirectedGraph[fromVertex].adjacentVertex.add(undirectedGraph[toVertex]);
         undirectedGraph[toVertex].adjacentVertex.add(undirectedGraph[fromVertex]);
      }
   }

   static void sortAdjacentVerticesOfEachVertex(Vertex[] undirectedGraph) {
      for (Vertex v : undirectedGraph) {
         v.sortAdjacentVertices();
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
