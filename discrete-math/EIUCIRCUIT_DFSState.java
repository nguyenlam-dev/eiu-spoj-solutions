import java.io.*;
import java.util.*;

public class EIUCIRCUIT_DFSState {
   static InputReader reader = new InputReader(System.in);
   static StringBuilder sb = new StringBuilder();

   public static void main(String[] args) throws Exception {
      int nVertices = reader.nextInt();
      int nEdges = reader.nextInt();
      Vertex[] vertices = createGraph(nVertices);
      connectEdges(nEdges, vertices);

      for (Vertex v : vertices) {
         if (v.state == 0) {
            DFS(v);
         }
      }

      appendCycle();
      print();
   }

   static Vertex[] createGraph(int numberOfVertices) {
      Vertex[] graph = new Vertex[numberOfVertices];
      for (int i = 0; i < numberOfVertices; i++) {
         graph[i] = new Vertex(i + 1);
      }
      return graph;
   }

   static void connectEdges(int numberOfEdges, Vertex[] vertices) {
      for (int i = 0; i < numberOfEdges; i++) {
         Vertex u = vertices[reader.nextInt() - 1];
         Vertex v = vertices[reader.nextInt() - 1];
         u.connect(v);
         v.connect(u);
      }
   }

   static List<Vertex> cyclePath = new ArrayList<>();
   static boolean found = false;

   static void DFS(Vertex current) {
      current.state = 1;
      for (Vertex next : current.adjacentV) {
         if (found)
            return;
         if (next.state == 0) {
            next.parent = current;
            DFS(next);
         } else if (next.state == 1 && next != current.parent) {
            found = true;
            Vertex tempV = current;

            while (tempV != next) {
               cyclePath.add(tempV);
               tempV = tempV.parent;
            }
            cyclePath.add(next);

            return;
         }
      }
      current.state = 2;
   }

   static void appendCycle() {
      if (found) {
         for (int i = cyclePath.size() - 1; i >= 0; i--) {
            sb.append(cyclePath.get(i).id).append(" ");
         }
      } else {
         sb.append("-1");
      }

   }

   static void print() {
      System.out.println(sb);
   }

   static class Vertex {
      int id;
      int state = 0;
      Vertex parent = null;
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
