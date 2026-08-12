import java.io.*;
import java.util.*;

class EIUWBT {

   public static void main(String[] args) {

      // INPUT
      int nVertices = reader.nextInt();
      Vertex[] graph = readGraph(nVertices);
      long totalWeight = readWeights(graph);
      connectEdges(graph, nVertices - 1);

      // PROCESS
      dfsComputeWeight(graph[1]);
      long[] best = findBestVertex(graph, totalWeight);

      // OUTPUT
      printResult(best);
   }

   // INPUT

   static Vertex[] readGraph(int nVertices) {
      Vertex[] graph = new Vertex[nVertices + 1];
      for (int i = 1; i <= nVertices; i++) {
         graph[i] = new Vertex(i);
      }
      return graph;
   }

   static long readWeights(Vertex[] graph) {
      long total = 0;
      for (int i = 1; i < graph.length; i++) {
         graph[i].weight = reader.nextLong();
         total += graph[i].weight;
      }
      return total;
   }

   static void connectEdges(Vertex[] graph, int nEdges) {
      for (int i = 0; i < nEdges; i++) {
         int u = reader.nextInt();
         int v = reader.nextInt();
         graph[u].connect(graph[v]);
         graph[v].connect(graph[u]);
      }
   }

   // PROCESS

   static void dfsComputeWeight(Vertex u) {
      u.visited = true;
      for (Vertex v : u.adjacent) {
         if (!v.visited) {
            dfsComputeWeight(v);
            u.weight += v.weight;
         }
      }
   }

   static long[] findBestVertex(Vertex[] graph, long totalWeight) {
      long[] best = new long[]{0, Long.MAX_VALUE, -1};
      int n = graph.length - 1;

      for (int i = 1; i <= n; i++) {
         Vertex u = graph[i];

         if (u.adjacent.size() == 2) {
            long[] TW = new long[]{0, 0, u.id};

            for (int j = 0; j < 2; j++) {
               Vertex v = u.adjacent.get(j);

               if (v.weight < u.weight) {
                  TW[j] = v.weight;
               } else {
                  TW[j] = totalWeight - u.weight;
               }
            }

            long diffBest = Math.abs(best[1] - best[0]);
            long diffCur = Math.abs(TW[1] - TW[0]);

            if (diffCur < diffBest) {
               best = TW;
            }
         }
      }

      return best;
   }

   // OUTPUT

   static void printResult(long[] result) {
      long id = result[2];

      if (id == -1) {
         System.out.println(-1);
         return;
      }

      long a = Math.min(result[0], result[1]);
      long b = Math.max(result[0], result[1]);

      System.out.print(id + " ");
      System.out.print(a + " ");
      System.out.print(b);
   }

   // ==========================
   // VERTEX CLASS
   // ==========================

   static class Vertex {
      public int id;
      public boolean visited = false;
      public long weight;
      public List<Vertex> adjacent = new ArrayList<>();

      public Vertex(int id) {
         this.id = id;
      }

      public void connect(Vertex v) {
         adjacent.add(v);
      }
   }

   // ==========================
   // FAST INPUT
   // ==========================

   static InputReader reader = new InputReader();

   static class InputReader {
      private final int BUFFER_SIZE = 1 << 16;
      private final byte[] buffer = new byte[BUFFER_SIZE];
      private int bufferPointer = 0, bytesRead = 0;
      private final InputStream rd;

      public InputReader() {
         this.rd = System.in;
      }

      private byte read() {
         if (bufferPointer == bytesRead) {
            bufferPointer = 0;
            try {
               bytesRead = rd.read(buffer, 0, BUFFER_SIZE);
            } catch (IOException e) {
               e.printStackTrace();
            }
            if (bytesRead == -1) return -1;
         }
         return buffer[bufferPointer++];
      }

      public int nextInt() {
         int c = read();
         while (c <= ' ') c = read();
         boolean neg = (c == '-');
         if (neg) c = read();
         int val = 0;
         while (c >= '0' && c <= '9') {
            val = val * 10 + (c - '0');
            c = read();
         }
         return neg ? -val : val;
      }

      public long nextLong() {
         int c = read();
         while (c <= ' ') c = read();
         boolean neg = (c == '-');
         if (neg) c = read();
         long val = 0;
         while (c >= '0' && c <= '9') {
            val = val * 10 + (c - '0');
            c = read();
         }
         return neg ? -val : val;
      }
   }
}
