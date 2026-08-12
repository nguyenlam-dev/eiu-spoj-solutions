import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class EIMKF {
    static Scanner reader = new Scanner(System.in);

    public static void main(String[] args) {
        int nVertices = reader.nextInt();
        int nEdges = reader.nextInt();

        Vertex[] graph = createGraph(nVertices);
        connectGraph(nEdges, graph);

        printNeighbours(graph);
    }

    public static Vertex[] createGraph(int nVertices) {
        Vertex[] graph = new Vertex[nVertices];

        for (int i = 0; i < graph.length; i++) {
            graph[i] = new Vertex(i);
        }

        return graph;
    }

    public static void connectGraph(int nEdges, Vertex[] graph) {
        for (int i = 0; i < nEdges; i++) {
            Vertex u = graph[reader.nextInt()];
            Vertex v = graph[reader.nextInt()];

            if (!u.hasNeighbour(v)) {
                v.connect(u);
                u.connect(v);
            }
        }
    }

    public static void printNeighbours(Vertex[] graph) {
        for (Vertex v : graph) {
            v.sortNeighbours();
            System.out.println(v.id + " " + v.getDegree() + " " + v.getNeighbourIds());
        }
    }

    static class Vertex {
        int id;
        List<Vertex> neighbours = new ArrayList<>();

        public Vertex(int id) {
            this.id = id;
        }

        public void connect(Vertex vertex) {
            neighbours.add(vertex);
        }

        public int getDegree() {
            return neighbours.size();
        }

        public boolean hasNeighbour(Vertex v) {
            return neighbours.contains(v);
        }

        public void sortNeighbours() {
            neighbours.sort((n1, n2) -> Integer.compare(n1.id, n2.id));
        }

        public String getNeighbourIds() {
            StringBuilder sb = new StringBuilder();

            for (Vertex neighbour : neighbours) {
                sb.append(neighbour.id).append(" ");
            }

            return sb.toString();
        }

    }
}
