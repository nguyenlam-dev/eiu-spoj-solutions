import java.io.*;
import java.util.*;

public class EICHTTRE {
   static InputReader reader = new InputReader(System.in);
   static StringBuilder sb = new StringBuilder();

   public static void main(String[] args) {
      int numberOfTestCases = reader.nextInt();

      for (int i = 0; i < numberOfTestCases; i++) {
         int numberOfVertices = reader.nextInt();
         int numberOfEdges = reader.nextInt();
         Vertex[] vertices = createGraph(numberOfVertices);
         connectEdges(numberOfEdges, vertices);

         if (numberOfEdges != numberOfVertices - 1) {
            sb.append("NO").append("\n");
            continue;
         }

         int count = 0;
         for (Vertex vertex : vertices) {
            if (!vertex.visited) {
               depthFirstSearch(vertex);
               count += 1;
            }
         }

         if (count > 1) {
            sb.append("NO");
         } else {
            sb.append("YES");
         }
         sb.append("\n");
      }

      System.out.print(sb);
   }

   static Vertex[] createGraph(int numberOfVertices) {
      Vertex[] graph = new Vertex[numberOfVertices];
      for (int i = 0; i < numberOfVertices; i++) {
         Vertex vertex = new Vertex(i);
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

   static void depthFirstSearch(Vertex v) {
      v.visited = true;
      for (Vertex vertex : v.adjacentVertices) {
         if (!vertex.visited) {
            depthFirstSearch(vertex);
         }
      }
   }

   static class Vertex {
      int id;
      boolean visited = false;
      List<Vertex> adjacentVertices = new ArrayList<>();

      public Vertex(int id) {
         this.id = id;
      }

      public void addAdjacentVertex(Vertex vertex) {
         adjacentVertices.add(vertex);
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
