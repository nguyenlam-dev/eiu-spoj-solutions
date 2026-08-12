import java.io.*;
import java.util.*;

class EIUMLMK2 {
   public static void main(String[] args) {
      // INPUT
      int nVertices = reader.nextInt();
      Vertex[] graph = readGraph(nVertices);
      connectEdges(nVertices - 1, graph);
      inputFunds(graph);
      long originalPrice = reader.nextLong();

      // PROCESS
      Vertex root = graph[0];
      DFS_Sell(root, originalPrice);

      // OUTPUT
      append(graph);
      print();
   }

   // PROCESS - LOGIC
   static int DFS_count(Vertex current) {
      int count = 1;
      current.visited = true;
      for (Vertex child : current.adjacentVertices) {
         if (!child.visited) {
            count += DFS_count(child);
         }
      }
      return count;
   }

   static void DFS_Sell(Vertex current, long intentionPrice) {
      current.visited = true;
      if (intentionPrice <= current.fund) {
         current.nProducts = 1;
         intentionPrice += intentionPrice / 10;
         for (Vertex child : current.adjacentVertices) {
            if (!child.visited) {
               if (intentionPrice > child.fund) {
                  current.nProducts += DFS_count(child);
               } else {
                  DFS_Sell(child, intentionPrice);
               }
            }
         }
      }
   }

   static class Vertex {
      int id;
      long fund;
      int nProducts;
      boolean visited = false;
      List<Vertex> adjacentVertices = new ArrayList<>();

      public Vertex(int id) {
         this.id = id;
      }

      public void connect(Vertex v) {
         adjacentVertices.add(v);
      }

      public void setFund(long funds) {
         this.fund = funds;
      }

      @Override
      public String toString() {
         StringBuilder stringBuilder = new StringBuilder();
         stringBuilder.append(nProducts).append(" ");
         return stringBuilder.toString();
      }
   }

   // INPUT
   static Vertex[] readGraph(int nVertices) {
      Vertex[] graph = new Vertex[nVertices];
      for (int i = 0; i < graph.length; i++) {
         graph[i] = new Vertex(i);
      }
      return graph;
   }

   static void connectEdges(int nEdges, Vertex[] graph) {
      for (int i = 0; i < nEdges; i++) {
         Vertex u = graph[reader.nextInt()];
         Vertex v = graph[reader.nextInt()];
         u.connect(v);
         v.connect(u);
      }
   }

   static void inputFunds(Vertex[] vertices) {
      for (Vertex vertex : vertices) {
         vertex.setFund(reader.nextLong());
      }
   }

   // OUTPUT
   static void append(Vertex[] vertices) {
      for (Vertex vertex : vertices) {
         sb.append(vertex.toString());
      }
   }

   static void print() {
      System.out.println(sb);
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
