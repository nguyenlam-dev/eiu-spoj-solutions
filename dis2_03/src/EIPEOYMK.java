import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.StringTokenizer;

public class EIPEOYMK {
   static InputReader reader = new InputReader(System.in);
   static StringBuilder sb = new StringBuilder();

   public static void main(String[] args) {
      int numberOfVertices = reader.nextInt();
      int numberOfEdges = reader.nextInt();

      Vertex[] undirectedGraph = createGraph(numberOfVertices);
      connectEdges(numberOfEdges, undirectedGraph);

      int root = reader.nextInt();
      BFS(undirectedGraph, undirectedGraph[root]);

      int numberOfQueries = reader.nextInt();
      appendByQueries(numberOfQueries);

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

   static Map<Integer, List<Vertex>> levelMap = new HashMap<>();

   static void BFS(Vertex[] graph, Vertex startVertex) {
      Queue<Vertex> vertices = new ArrayDeque<>();
      startVertex.visited = true;
      startVertex.distance = 0;
      vertices.add(startVertex);

      List<Vertex> level0 = new ArrayList<>();
      level0.add(startVertex);

      levelMap.put(0, level0);

      while (!vertices.isEmpty()) {
         Vertex currentVertex = vertices.poll();
         for (Vertex vertex : currentVertex.adjacentVertices) {
            if (!vertex.visited) {
               vertex.visited = true;
               vertex.distance = currentVertex.distance + 1;
               vertices.add(vertex);

               List<Vertex> inLevelVertices = levelMap.computeIfAbsent(vertex.distance, ArrayList::new);
               inLevelVertices.add(vertex);
            }
         }
      }
   }

   static void appendByQueries(int numberOfQueries) {
      for (int i = 0; i < numberOfQueries; i++) {
         int kLevel = reader.nextInt();

         List<Vertex> vertices = levelMap.get(kLevel);

         if (vertices == null) {
            sb.append(-1);
         } else {
            vertices.sort((v1, v2) -> Integer.compare(v1.id, v2.id));
            for (Vertex vertex : vertices) {
               sb.append(vertex.id).append(" ");
            }
         }
         sb.append("\n");
      }
   }

   static void printResult() {
      System.out.println(sb);
   }

   static class Vertex {
      int id;
      boolean visited = false;
      int distance = Integer.MAX_VALUE;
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
