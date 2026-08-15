import java.io.*;
import java.util.*;

class EIMINDISTA_DIJSKTRA_VER1 {
   public static void main(String[] args) {
      int nVertices = reader.nextInt();
      int nEdges = reader.nextInt();
      Vertex[] vertices = readGraph(nVertices);
      connectEdges(nEdges, vertices);
      Dijkstra(vertices);
      append(vertices);
      print();
   }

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
         int cost = reader.nextInt();

         u.connect(v, cost);
         v.connect(u, cost);
      }
   }

   static void Dijkstra(Vertex[] vertices) {
      PriorityQueue<Vertex> pq = new PriorityQueue<>((v1, v2) -> v1.cost - v2.cost);
      vertices[0].cost = 0;
      pq.add(vertices[0]);

      while (!pq.isEmpty()) {
         Vertex minVertex = pq.poll();

         if (minVertex.visited)
            continue;
         minVertex.visited = true;

         Vertex current = vertices[minVertex.id];
         for (Edge e : current.adjacentEdges) {
            Vertex v = e.endPoint;
            int cost = e.cost;

            if (!v.visited && v.cost > current.cost + cost){
               v.cost = current.cost + cost;
               v.previous = current;

               Vertex clone = new Vertex(v.id);
               clone.cost = v.cost;

               pq.add(clone);
            }
         }
      }
   }

   static void append(Vertex[] vertices) {
      for (int i = 1; i < vertices.length; i++) {
         sb.append(vertices[i]);
      }
   }

   static void print() {
      System.out.println(sb);
   }

   static class Vertex {
      int id;
      int cost = Integer.MAX_VALUE;
      Vertex previous = null;
      boolean visited = false;
      List<Edge> adjacentEdges = new ArrayList<>();

      public Vertex(int id) {
         this.id = id;
      }

      public void connect(Vertex v, int cost) {
         adjacentEdges.add(new Edge(v, cost));
      }

      @Override
      public String toString() {
         StringBuilder stringBuilder = new StringBuilder();
         if (cost == Integer.MAX_VALUE) {
            stringBuilder.append(-1).append(" ");
         } else {
            stringBuilder.append(cost).append(" ");
         }
         return stringBuilder.toString();
      }
   }

   static class Edge {
      Vertex endPoint;
      int cost;

      public Edge(Vertex endPoint, int cost) {
         this.endPoint = endPoint;
         this.cost = cost;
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
