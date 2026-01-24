import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class EIPRF_Treasures {
   static InputReader reader = new InputReader(System.in);
   static StringBuilder sb = new StringBuilder();

   public static void main(String[] args) {
      int nVertices = reader.nextInt();
      int nEdges = reader.nextInt();

      Vertex[] vertices = readGraph(nVertices);
      connectEdges(nEdges, vertices);

      Vertex root = vertices[0];
      DFS(root);

      appendCycle();
      printResult();
   }

   static Vertex[] readGraph(int numberOfVertices) {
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

   static List<Vertex> cyclePath = new ArrayList<>();

   static void DFS(Vertex current){
      current.visited = true;
      for (Vertex next : current.adjacentVertices) {
         if (!next.visited) {
            next.parent = current;
            DFS(next);
         } else if (next.id == 0) {
            List<Vertex> tempCycle = new ArrayList<>();
            Vertex tempV = current;

            while(tempV != null) {
               tempCycle.add(tempV);
               tempV = tempV.parent;
            }

            if (tempCycle.size() >= 3) {
               cyclePath = tempCycle;
               break;
            }
         }
      }
   }

   static void appendCycle() {
      for (int i = cyclePath.size() - 1; i >= 0; i--) {
         Vertex v = cyclePath.get(i);
         sb.append(v.toString());
      }
   }

   static void printResult() {
      System.out.println(sb);
   }

   static class Vertex {
      int id;
      boolean visited = false;
      Vertex parent = null;
      List<Vertex> adjacentVertices = new ArrayList<>();

      public Vertex(int id) {
         this.id = id;
      }

      public void connect(Vertex vertex) {
         adjacentVertices.add(vertex);
      }

      @Override
      public String toString() {
         StringBuilder sBuilder = new StringBuilder();
         sBuilder.append(id).append(" ");
         return sBuilder.toString();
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
