import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class EIHCON {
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

            v.connect(u);
        }
    }

    public static void doQueries(int nQueries, Vertex[] graph) {
        for (int i = 0; i < nQueries; i++) {
            Vertex a = graph[reader.nextInt()];
            Vertex b = graph[reader.nextInt()];

            if (a.isPathExists(b)) {
                System.out.println("Y");
            } else {
                System.out.println("N");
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

        public boolean isPathExists(Vertex vertex) {
            if (adjacentVertices.contains(vertex)) {
                return true;
            }

            for (Vertex v : adjacentVertices) {
                if (v.adjacentVertices.contains(vertex)) {
                    return true;
                }
            }

            return false;
        }
    }
}
