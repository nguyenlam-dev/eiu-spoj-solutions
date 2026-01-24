import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class EITRGROUP {
   static InputReader reader = new InputReader(System.in);
   static StringBuilder sb = new StringBuilder();

   public static void main(String[] args) throws Exception {
      int nVertices = reader.nextInt();
      int nEdges = reader.nextInt();
      Vertex[] vertices = createGraph(nVertices);
      connectEdges(nEdges, vertices);

      // Root doesn't have parent!
      for (Vertex v : vertices) {
         if (!v.parent) {
            DFS(v, 1);
            break;
         }
      }

      System.out.println(height);
   }

   static Vertex[] createGraph(int numberOfVertices) {
      Vertex[] graph = new Vertex[numberOfVertices];
      for (int i = 0; i < numberOfVertices; i++) {
         graph[i] = new Vertex(i);
      }
      return graph;
   }

   static void connectEdges(int numberOfEdges, Vertex[] vertices) {
      for (int i = 0; i < numberOfEdges; i++) {
         Vertex u = vertices[reader.nextInt()];
         Vertex v = vertices[reader.nextInt()];
         u.connect(v);
      }
   }

   static int height = 0;

   static void DFS(Vertex current, int level) {
      current.level = level;
      height = Math.max(current.level, height);
      current.visited = true;
      for (Vertex next : current.adjacentVertices) {
         if (!next.visited) {
            DFS(next, level + 1);
         }
      }
   }

   static class Vertex {
      int id;
      boolean visited = false;
      boolean parent = false;
      int level = 0;
      List<Vertex> adjacentVertices = new ArrayList<>();

      public Vertex(int id) {
         this.id = id;
      }

      public void connect(Vertex v) {
         adjacentVertices.add(v);
         v.parent = true;
      }
   }

   /* Don't see below */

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
