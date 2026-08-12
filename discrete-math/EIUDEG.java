import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class EIUDEG {
    static Scanner reader = new Scanner(System.in);

    public static void main(String[] args) {
        int nVertices = reader.nextInt();
        int nEdges = reader.nextInt();

        Vertex[] graph = createGraph(nVertices);
        connectGraph(nEdges, graph);

        getDegrees(graph);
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
            u.connect(v);
        }
    }

    public static void getDegrees(Vertex[] graph) {
        for (int i = 1; i < graph.length; i++) {
            Vertex vertex = graph[i];
            System.out.print(vertex.getDegree() + " ");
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

        public int getDegree() {
            return adjacentVertices.size();
        }
    }
}
