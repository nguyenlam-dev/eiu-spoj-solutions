import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class EIHCON2 {
    static Scanner reader = new Scanner(System.in);

    public static void main(String[] args) {
        int nVertices = reader.nextInt();
        int nEdges = reader.nextInt();
        int nQueries = reader.nextInt();

        Vertex[] graph = createGraph(nVertices);
        connectGraph(nEdges, graph);

        doQueries(nQueries, graph);
    }

    public static Vertex[] createGraph(int nVertices) {
        Vertex[] graph = new Vertex[nVertices + 1];

        for (int i = 1; i < graph.length; i++) {
            graph[i] = new Vertex(i);
        }

        return graph;
    }

    public static void connectGraph(int nEdges, Vertex[] graph) {
        for (int i = 0; i < nEdges; i++) {
            Vertex u = graph[reader.nextInt()];
            Vertex v = graph[reader.nextInt()];

            u.connect(v);
        }
    }

    public static void doQueries(int nQueries, Vertex[] graph) {
        for (int i = 0; i < nQueries; i++) {
            Vertex a = graph[reader.nextInt()];
            Vertex b = graph[reader.nextInt()];

            Vertex x = graph[reader.nextInt()];
            Vertex y = graph[reader.nextInt()];

            if (a.isPathExists(b, x, y)) {
                System.out.println("Yes");
            } else {
                System.out.println("No");
            }
        }
    }

    static class Vertex {
        int id;
        List<Vertex> adjacentVertices = new ArrayList<>();

        public Vertex(int id) {
            this.id = id;
        }

        public void connect(Vertex vertex) {
            adjacentVertices.add(vertex);
        }

        public boolean isContainsNeighbour(Vertex v) {
            return adjacentVertices.contains(v);
        }

        public boolean isPathExists(Vertex b, Vertex removeX, Vertex removeY) {
            if (isContainsNeighbour(b) && !(this == removeX && b == removeY)) {
                return true;
            }

            for (Vertex neighbour : adjacentVertices) {
                if(this == removeX && neighbour == removeY){
                    continue;
                }

                if(neighbour.isContainsNeighbour(b)) {
                    if (neighbour == removeX && b == removeY) {
                        continue;
                    }
                    return true;
                }
            }

            return false;
        }

    }
}
