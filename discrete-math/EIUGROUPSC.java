import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class EIUGROUPSC {
    static final Scanner SCANNER = new Scanner(System.in);
    static final StringBuilder STRINGBUILDER = new StringBuilder();

    public static void main(String[] args) {
        int nVertices = SCANNER.nextInt();
        int nEdges = SCANNER.nextInt();

        Vertex[] graph = createGraph(nVertices);
        connectGraph(nEdges, graph);

        traverseEachCC(graph);
        System.out.println(STRINGBUILDER.toString());
    }

    public static Vertex[] createGraph(int nVertices) {
        Vertex[] graph = new Vertex[nVertices];

        for (int i = 0; i < graph.length; i++) {
            graph[i] = new Vertex(i, SCANNER.nextDouble());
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

    public static List<Vertex> connectedComponent;

    public static void traverseEachCC(Vertex[] graph) {
        for (Vertex vertex : graph) {
            if (!vertex.visited) {
                connectedComponent = new ArrayList<>();
                DFS(vertex);

                sortConnectedComponent();
                appendEachCC();
            }
        }
    }

    private static void sortConnectedComponent() {
        connectedComponent.sort(
                Comparator.comparingDouble((Vertex v) -> v.score)
                        .thenComparingInt((Vertex v) -> v.id));
    };

    private static void appendEachCC() {
        double lowest = connectedComponent.get(0).score;
        double highest = connectedComponent.get(connectedComponent.size() - 1).score;
        STRINGBUILDER.append(highest).append(" ")
                .append(lowest)
                .append("\n");
    }

    public static void DFS(Vertex current) {
        current.visited = true;
        connectedComponent.add(current);
        for (Vertex next : current.neighbours) {
            if (!next.visited) {
                DFS(next);
            }
        }
    }

    static class Vertex {
        int id;
        boolean visited;
        double score;
        List<Vertex> neighbours = new ArrayList<>();

        public Vertex(int id, double score) {
            this.id = id;
            this.score = score;
        }

        public void connect(Vertex vertex) {
            neighbours.add(vertex);
        }
    }
}
