import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

class WTRABS {
   public static void main(String[] args) {
      int nVertices = reader.nextInt();
      Vertex[] directedGraph = readGraph(nVertices);
      connectEdges(nVertices - 1, directedGraph);
      DFS(directedGraph[0]);
      append(directedGraph);
      print();
   }

   static Vertex[] readGraph(int nVertices) {
      Vertex[] graph = new Vertex[nVertices];
      for (int i = 0; i < nVertices; i++) {
         graph[i] = new Vertex(i, reader.nextDouble());
      }
      return graph;
   }

   static void connectEdges(int nEdges, Vertex[] graph) {
      for (int i = 0; i < nEdges; i++) {
         Vertex u = graph[reader.nextInt()];
         Vertex v = graph[reader.nextInt()];
         v.connect(u);
      }
   }

   static void DFS(Vertex current) {
      current.visited = true;
      if (current.hasNoChildren()) {
         return;
      }

      double dividedWater = current.waterAmount / current.adjVertices.size();
      current.waterAmount = 0;

      for (Vertex next : current.adjVertices) {
         if (!next.visited) {
            next.waterAmount += dividedWater;
            DFS(next);
         }
      }

   }

   static void append(Vertex[] graph) {
      for (Vertex vertex : graph) {
         if (vertex.waterAmount > 0) {
            sb.append(vertex.toString());
         }
      }
   }

   static void print() {
      System.out.println(sb);
   }

   static class Vertex {
      int id;
      double waterAmount;
      boolean visited = false;
      List<Vertex> adjVertices = new ArrayList<>();

      public Vertex(int id, double waterAmount) {
         this.id = id;
         this.waterAmount = waterAmount;
      }

      void connect(Vertex v) {
         adjVertices.add(v);
      }

      boolean hasNoChildren() {
         return adjVertices.isEmpty();
      }

      @Override
      public String toString() {
         StringBuilder stringBuilder = new StringBuilder();
         stringBuilder.append(id).append(" ").append(waterAmount).append("\n");
         return stringBuilder.toString();
      }

   }

   // Don't see below
   static InputReader reader = new InputReader();
   static StringBuilder sb = new StringBuilder();
   static Random rd = new Random();

   static class InputReader {
      private int BUFFER_SIZE = 1 << 16;
      private byte[] buffer = new byte[BUFFER_SIZE];
      private int bufferPointer = 0, bytesRead = 0;
      private InputStream rd;

      public InputReader() {
         this.rd = System.in;
      }

      private byte read() {
         if (bufferPointer == bytesRead) {
            bufferPointer = 0;
            try {
               bytesRead = rd.read(buffer, bufferPointer, BUFFER_SIZE);
            } catch (IOException e) {
               e.printStackTrace();
            }
            if (bytesRead == -1) {
               return -1;
            }
         }
         return buffer[bufferPointer++];
      }

      public boolean hasNext() {
         int c = read();
         while (c <= ' ' && c != -1) {
            c = read();
         }
         if (c == -1) {
            return false;
         }
         bufferPointer--;
         return true;
      }

      public int nextInt() {
         int number = 0;
         int c = read();
         while (c <= ' ') {
            c = read();
         }
         boolean negative = (c == '-');
         if (negative) {
            c = read();
         }
         do {
            number = number * 10 + (c - '0');
            c = read();
         } while (c >= '0' && c <= '9');
         return negative ? -number : number;
      }

      public long nextLong() {
         long number = 0L;
         int c = read();
         while (c <= ' ') {
            c = read();
         }
         boolean negative = (c == '-');
         if (negative) {
            c = read();
         }
         do {
            number = number * 10 + (c - '0');
            c = read();
         } while (c >= '0' && c <= '9');
         return negative ? -number : number;
      }

      public String next() {
         int c = read();
         while (c <= ' ') {
            c = read();
         }
         StringBuilder t = new StringBuilder();
         do {
            t.append((char) c);
            c = read();
         } while (c > ' ');
         return t.toString();
      }

      public String nextLine() {
         int c = read();
         while (c == '\n' || c == '\r') {
            c = read();
         }
         StringBuilder t = new StringBuilder();
         while (c != '\n' && c != '\r' && c != -1) {
            t.append((char) c);
            c = read();
         }
         return t.toString();
      }

      public double nextDouble() {
         return Double.parseDouble(next());
      }

      public char nextChar() {
         int c = read();
         while (c <= ' ') {
            c = read();
         }
         return (char) c;
      }
   }
}
