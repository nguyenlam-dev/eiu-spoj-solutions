import java.io.*;
import java.util.*;

class EIFBF2 {
   static int largestId;
   static int nMen = 0;
   static int nWomen = 0;
   static List<Vertex> visitedVertices = new ArrayList<>();
   static List<Component> components = new ArrayList<>();

   public static void main(String[] args) {
      int nVertices = reader.nextInt();
      int nEdges = reader.nextInt();
      Vertex[] unGraph = readGraph(nVertices);
      connectEdges(nEdges, unGraph);

      for (Vertex vertex : unGraph) {
         if (!vertex.visited) {
            nMen = 0;
            nWomen = 0;
            visitedVertices.clear();
            DFS(vertex);
            for (Vertex current: visitedVertices) {
               components.add(new Component(current.id, nMen, nWomen));
            }
         }
      }
      sortComponents();
      appendComponents();
      printResult();
   }

   static Vertex[] readGraph(int nVertices) {
      Vertex[] graph = new Vertex[nVertices];
      for (int i = 0; i < nVertices; i++) {
         String gender = reader.next();
         graph[i] = new Vertex(i + 1, gender);
      }
      return graph;
   }

   static void connectEdges(int nEdges, Vertex[] graph) {
      for (int i = 0; i < nEdges; i++) {
         Vertex u = graph[reader.nextInt() - 1];
         Vertex v = graph[reader.nextInt() - 1];
         if (!u.adjacentVertices.contains(v)) {
            u.add(v);
            v.add(u);
         }
      }
   }

   static void DFS(Vertex current) {
      current.visited = true;
      visitedVertices.add(current);
      if (current.isMen()) {
         nMen++;
      } else {
         nWomen++;
      }

      for (Vertex next : current.adjacentVertices) {
         if (!next.visited) {
            DFS(next);
         }
      }
   }

   static void sortComponents() {
      components.sort((c1, c2) -> Integer.compare(c1.represent, c2.represent));
   }

   static void appendComponents() {
      for (Component component : components) {
         component.append();
      }
   }

   static void printResult() {
      System.out.println(sb);
   }

   static class Vertex {
      int id;
      boolean visited = false;
      String gender;
      List<Vertex> adjacentVertices = new ArrayList<>();

      public Vertex(int id, String gender) {
         this.id = id;
         this.gender = gender;
      }

      public void add(Vertex vertex) {
         adjacentVertices.add(vertex);
      }

      public boolean isMen() {
         if (gender.equalsIgnoreCase("Nam")) {
            return true;
         }
         return false;
      }
   }

   static class Component {
      int represent;
      int numberOfMen = 0;
      int numberOfWomen = 0;

      public Component(int represent, int numberOfMen, int numberOfWomen) {
         this.represent = represent;
         this.numberOfMen = numberOfMen;
         this.numberOfWomen = numberOfWomen;
      }

      public void append() {
         sb.append(represent).append(" ").append(numberOfMen).append(" ").append(numberOfWomen).append("\n");
      }
   }

   // Do not see below //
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
