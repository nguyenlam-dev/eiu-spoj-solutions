import java.io.*;
import java.util.*;

public class EIMINDIS {
   static InputReader reader = new InputReader(System.in);
   static StringBuilder sb = new StringBuilder();

   public static void main(String[] args) throws Exception {
      int nVertices = reader.nextInt();
      Vertex[] vertices = createGraph(nVertices);
      connectEdges(nVertices - 1, vertices);

      DFS(vertices[0]);

      Vertex firstFarthest = farthestV;
      farthestV = null;
      reset(vertices);
      DFS(firstFarthest);

      Vertex center = findCenter(farthestV);

      System.out.println(center.id);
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

   static Vertex farthestV = null;

   static void updateFarthestV(Vertex v) {
      if (farthestV == null
            || farthestV.lengthFromRoot < v.lengthFromRoot
            || (farthestV.lengthFromRoot == v.lengthFromRoot && v.id < farthestV.id)) {
         farthestV = v;
      }
   }

   static void DFS(Vertex current) {
      current.visited = true;
      updateFarthestV(current);
      for (Vertex next : current.adjacentV) {
         if (!next.visited) {
            next.lengthFromRoot = current.lengthFromRoot + 1;
            next.parent = current;
            DFS(next);
         }
      }
   }

   static void reset(Vertex[] vertices) {
      for (Vertex v : vertices) {
         v.visited = false;
         v.parent = null;
         v.lengthFromRoot = 0;
      }
   }

   static List<Vertex> findPath(Vertex v) {
      List<Vertex> path = new ArrayList<>();
      while (v != null) {
         path.add(v);
         v = v.parent;
      }
      return path;
   }

   static Vertex findCenter(Vertex v) {
      List<Vertex> path = findPath(v);
      Collections.reverse(path);

      int pathSize = path.size();
      if (path.size() % 2 == 0) {
         Vertex v1 = path.get((pathSize / 2) - 1);
         Vertex v2 = path.get(pathSize / 2);
         return v1.id < v2.id ? v1 : v2;
      } else {
         return path.get(pathSize / 2);
      }
   }

   static class Vertex {
      int id;
      boolean visited = false;
      Vertex parent = null;
      int lengthFromRoot = 0;
      List<Vertex> adjacentV = new ArrayList<>();

      public Vertex(int id) {
         this.id = id;
      }

      public void connect(Vertex v) {
         adjacentV.add(v);
      }
   }

   /*
    * ======================================
    * JUST READER, DON'T SEE BELOW.
    * ======================================
    */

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
