import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class EIBIPARTITE {
   static InputReader reader = new InputReader(System.in);
   static StringBuilder sb = new StringBuilder();

   public static void main(String[] args) throws Exception {
      int nTests = reader.nextInt();

      for (int i = 0; i < nTests; i++) {
         int nVertices = reader.nextInt();
         int nEdges = reader.nextInt();

         Vertex[] vertices = createGraph(nVertices);
         connectEdges(nEdges, vertices);

         boolean isBipartite = true;
         for (Vertex vertex : vertices) {
            if (!vertex.visited) {
               isBipartite = DFS(vertex, 1);
               if (!isBipartite) {
                  break;
               }
            }
         }

         append(isBipartite);
      }

      print();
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
         v.connect(u);
      }
   }

   static boolean DFS(Vertex current, int color) {
      current.visited = true;
      current.color = color;

      for (Vertex next : current.adjacentVertices) {
         if (!next.visited) {
            if (!DFS(next, 3 - color)) {
               return false;
            }
         } else {
            if (next.color == color) {
               return false;
            }
         }
      }
      return true;
   }

   static void append(boolean isBipartite) {
      if (isBipartite) {
         sb.append("Yes").append("\n");
      } else {
         sb.append("No").append("\n");
      }
   }

   static void print() {
      System.out.println(sb);
   }

   static class Vertex {
      int id;
      boolean visited = false;
      int color;
      List<Vertex> adjacentVertices = new ArrayList<>();

      public Vertex(int id) {
         this.id = id;
      }

      public void connect(Vertex v) {
         adjacentVertices.add(v);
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
