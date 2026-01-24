import java.io.*;
import java.util.*;

class EIUBFS1 {
   static InputReader reader = new InputReader(System.in);
   static StringBuilder sb = new StringBuilder();

   public static void main(String[] args) {
      int nVertices = reader.nextInt();
      int nEdges = reader.nextInt();

      Vertex[] directedGraph = readGraph(nVertices);
      connectEdges(nEdges, directedGraph);
      sortAdjencencyLists(directedGraph);
      BFS(directedGraph[0]);
      printResult();
   }

   static Vertex[] readGraph(int nVertices) {
      Vertex[] graph = new Vertex[nVertices];
      for (int i = 0; i < nVertices; i++) {
         graph[i] = new Vertex(i);
      }
      return graph;
   }

   static void connectEdges(int nEdges, Vertex[] graph) {
      for (int i = 0; i < nEdges; i++) {
         Vertex u = graph[reader.nextInt()];
         Vertex v = graph[reader.nextInt()];
         u.add(v);
      }
   }

   static void sortAdjencencyLists(Vertex[] graph) {
      for (Vertex vertex : graph) {
         vertex.sortAdjacentVertices();
      }
   }

   static void BFS(Vertex root) {
      Queue<Vertex> vertexQueue = new ArrayDeque<>();
      root.visited = true;
      vertexQueue.add(root);

      while (!vertexQueue.isEmpty()) {
         Vertex current = vertexQueue.poll();
         sb.append(current.id).append(" ");
         for (Vertex next : current.adjacentVertices) {
            if (!next.visited) {
               next.visited = true;
               vertexQueue.add(next);
            }
         }
      }
   }

   static void printResult() {
      System.out.println(sb);
   }

   static class Vertex {
      int id;
      boolean visited = false;
      List<Vertex> adjacentVertices = new ArrayList<>();

      public Vertex(int id) {
         this.id = id;
      }

      public void add(Vertex vertex) {
         if (!adjacentVertices.contains(vertex)) {
            adjacentVertices.add(vertex);
         }
      }

      public void sortAdjacentVertices() {
         adjacentVertices.sort((v1, v2) -> v1.id - v2.id);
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
