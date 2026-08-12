import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.StringTokenizer;

public class EIUBFS2 {
   static InputReader reader = new InputReader(System.in);
   static StringBuilder sb = new StringBuilder();

   public static void main(String[] args) {
      int numberOfVertices = reader.nextInt();
      int numberOfEdges = reader.nextInt();

      Vertex[] undirectedGraph = createGraph(numberOfVertices);
      connectEdges(numberOfEdges, undirectedGraph);
      sortAdjacentVerticesEachVertex(undirectedGraph);
      breadthFirstSearch(undirectedGraph, undirectedGraph[0]);
      printResult();
   }

   static Vertex[] createGraph(int numberOfVertices) {
      Vertex[] graph = new Vertex[numberOfVertices];
      for (int i = 0; i < numberOfVertices; i++) {
         graph[i] = new Vertex(i);
      }
      return graph;
   }

   static void connectEdges(int numberOfEdges, Vertex[] directedGraph) {
      for (int i = 0; i < numberOfEdges; i++) {
         addIfNotConnected(directedGraph);
      }
   }

   static void addIfNotConnected(Vertex[] directedGraph) {
      int fromVertex = reader.nextInt();
      int toVertex = reader.nextInt();

      Vertex vertexStart = directedGraph[fromVertex];
      Vertex vertexEnd = directedGraph[toVertex];

      if (!vertexStart.adjacentVertices.contains(vertexEnd)) {
         vertexStart.addAdjacentVertex(vertexEnd);
         vertexEnd.addAdjacentVertex(vertexStart);
      }
   }

   static void sortAdjacentVerticesEachVertex(Vertex[] graph) {
      for (Vertex vertex : graph) {
         vertex.sortAdjacentVertices();
      }
   }

   static void breadthFirstSearch(Vertex[] graph, Vertex startVertex) {
      Queue<Vertex> vertices = new ArrayDeque<>();
      startVertex.visited = true;
      vertices.add(startVertex);

      while (!vertices.isEmpty()) {
         Vertex currentVertex = vertices.poll();
         sb.append(currentVertex.id).append(" ");
         for (Vertex vertex : currentVertex.adjacentVertices) {
            if (vertex.visited == false) {
               vertex.visited = true;
               vertices.add(vertex);
            }
         }
      }
   }

   static void printResult() {
      System.out.println(sb);
   }

   static class Vertex {
      int id;
      boolean visited = false;
      List<Vertex> adjacentVertices = new ArrayList<>();

      public Vertex(int id) {
         this.id = id;
      }

      public void addAdjacentVertex(Vertex vertex) {
         adjacentVertices.add(vertex);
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
