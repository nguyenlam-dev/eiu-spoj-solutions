import java.util.PriorityQueue;
import java.util.Scanner;

public class EIMINSPAN_KRUSKAL {

    static final Scanner SCANNER = new Scanner(System.in);

    static PriorityQueue<Edge> priorityQueue =
            new PriorityQueue<>((e1, e2) -> Long.compare(e1.weight, e2.weight));

    static int selectedEdgeCount;

    public static void main(String[] args) {
        int numberOfVertices = SCANNER.nextInt();
        int numberOfEdges = SCANNER.nextInt();

        Vertex[] graph = createGraph(numberOfVertices);
        readEdges(numberOfEdges, graph);

        long totalWeight = kruskal(numberOfVertices);

        if (selectedEdgeCount == numberOfVertices - 1) {
            System.out.print(totalWeight);
        } else {
            System.out.print(-1);
        }
    }

    public static long kruskal(int numberOfVertices) {
        long totalWeight = 0;
        selectedEdgeCount = 0;

        while (!priorityQueue.isEmpty()
                && selectedEdgeCount < numberOfVertices - 1) {

            Edge edge = priorityQueue.poll();

            Vertex rootU = find(edge.startPoint);
            Vertex rootV = find(edge.endPoint);

            if (rootU != rootV) {
                unionBySize(rootU, rootV);

                totalWeight += edge.weight;
                selectedEdgeCount++;
            }
        }

        return totalWeight;
    }

    public static Vertex find(Vertex vertex) {
        if (vertex.parent != vertex) {
            vertex.parent = find(vertex.parent);
        }

        return vertex.parent;
    }

    public static void unionBySize(Vertex rootU, Vertex rootV) {
        if (rootU.size < rootV.size) {
            rootU.parent = rootV;
            rootV.size += rootU.size;
        } else {
            rootV.parent = rootU;
            rootU.size += rootV.size;
        }
    }

    public static Vertex[] createGraph(int numberOfVertices) {
        Vertex[] graph = new Vertex[numberOfVertices];

        for (int i = 0; i < numberOfVertices; i++) {
            graph[i] = new Vertex(i);
        }

        return graph;
    }

    public static void readEdges(int numberOfEdges, Vertex[] graph) {
        for (int i = 0; i < numberOfEdges; i++) {
            Vertex u = graph[SCANNER.nextInt()];
            Vertex v = graph[SCANNER.nextInt()];
            long weight = SCANNER.nextLong();

            priorityQueue.add(new Edge(u, v, weight));
        }
    }

    static class Vertex {
        int id;
        int size = 1;
        Vertex parent;

        public Vertex(int id) {
            this.id = id;
            this.parent = this;
        }
    }

    static class Edge {
        Vertex startPoint;
        Vertex endPoint;
        long weight;

        public Edge(Vertex startPoint, Vertex endPoint, long weight) {
            this.startPoint = startPoint;
            this.endPoint = endPoint;
            this.weight = weight;
        }
    }
}
