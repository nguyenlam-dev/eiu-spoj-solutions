import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class EIUDFS2 {
    static final Scanner SCANNER = new Scanner(System.in);
    static final StringBuilder STRINGBUILDER = new StringBuilder();

    public static void main(String[] args) {
        int nVertices = SCANNER.nextInt();
        int nEdges = SCANNER.nextInt();

        Vertex[] graph = createGraph(nVertices);
        connectGraph(nEdges, graph);

        sortNeighboursEachNode(graph);

        DFS(graph[0]);

        printOrderVisitedVertices();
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
            Vertex u = graph[SCANNER.nextInt()];
            Vertex v = graph[SCANNER.nextInt()];

            u.connect(v);
            v.connect(u);
        }
    }

    public static void sortNeighboursEachNode(Vertex[] graph) {
        for (Vertex vertex : graph) {
            vertex.sortNeighbours();
        }
    }

    public static void DFS(Vertex current) {
        current.visited = true;
        STRINGBUILDER.append(current.id).append(" ");
        for (Vertex next : current.neighbours) {
            if (!next.visited) {
                DFS(next);
            }
        }
    }

    public static void printOrderVisitedVertices() {
        System.out.println(STRINGBUILDER.toString());
    }

    static class Vertex {
        int id;
        boolean visited;
        List<Vertex> neighbours = new ArrayList<>();

        public Vertex(int id) {
            this.id = id;
        }

        public void connect(Vertex vertex) {
            neighbours.add(vertex);
        }

        public void sortNeighbours() {
            neighbours.sort((v1, v2) -> Integer.compare(v1.id, v2.id));
        }
    }
}
