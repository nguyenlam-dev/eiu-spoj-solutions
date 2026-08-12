import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class EICONP {
   static InputReader reader = new InputReader(System.in);
   static StringBuilder sb = new StringBuilder();

   public static void main(String[] args) {
      int nVertices = reader.nextInt();
      int nEdges = reader.nextInt();

      Vertex[] unGraph = new Vertex[nVertices];

      for (int i = 0; i < nVertices; i++) {
         unGraph[i] = new Vertex(i);
      }

      for (int i = 0; i < nEdges; i++) {
         Vertex u = unGraph[reader.nextInt()];
         Vertex v = unGraph[reader.nextInt()];
         u.connect(v);
      }


      for (Vertex vertex : unGraph) {
         if(!vertex.visited) {
            int smallest = vertex.id;

            countVertices = 0;
            countDegrees = 0;
            depthFirstSearch(vertex);
            int countEdges = countDegrees / 2;
            sb.append(smallest).append(" ").append(countVertices).append(" ").append(countEdges).append("\n");
         }
      }

      System.out.println(sb);
   }
   static int countVertices;
   static int countDegrees;
   static void depthFirstSearch(Vertex v) {
      v.visited = true;
      countVertices++;
      countDegrees += v.adjacentVertices.size();
      for (Vertex vertex : v.adjacentVertices) {
         if (!vertex.visited) {
            depthFirstSearch(vertex);
         }
      }
   }

   static class Vertex {
      int id;
      List<Vertex> adjacentVertices = new ArrayList<>();
      boolean visited = false;

      public Vertex(int id) {
         this.id = id;
      }

      public void connect(Vertex v) {
         adjacentVertices.add(v);
         v.adjacentVertices.add(this);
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
