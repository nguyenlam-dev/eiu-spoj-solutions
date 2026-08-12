import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class EI23241Q1 {
    static final Scanner SCANNER = new Scanner(System.in);
    static final StringBuilder STRINGBUILDER = new StringBuilder();

    public static void main(String[] args) {
        int nGraphs = SCANNER.nextInt();

        checkGraphs(nGraphs);

        System.out.print(STRINGBUILDER.toString());
    }

    public static void checkGraphs(int nGraphs) {
        for (int i = 0; i < nGraphs; i++) {
            int nVertices = SCANNER.nextInt();
            int nEdges = SCANNER.nextInt();

            Vertex[] graph = createGraph(nVertices);
            connectGraph(nEdges, graph);
            appendResult(graph);
        }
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
            Vertex u = graph[SCANNER.nextInt()];
            Vertex v = graph[SCANNER.nextInt()];

            u.connect(v);
            v.connect(u);
        }
    }

    public static void appendResult(Vertex[] graph) {
        if (isConnectedGraph(graph)) {
            STRINGBUILDER.append("YES\n");
        } else {
            STRINGBUILDER.append("NO\n");
        }
    }

    private static boolean isConnectedGraph(Vertex[] graph) {
        int count = 0;
        for (int i = 1; i < graph.length; i++) {
            Vertex vertex = graph[i];

            if (!vertex.visited) {
                DFS(vertex);
                count++;

                if (count > 1) {
                    return false;
                }
            }
        }

        return true;
    }

    public static void DFS(Vertex current) {
        current.visited = true;
        for (Vertex next : current.neighbours) {
            if (!next.visited) {
                DFS(next);
            }
        }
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
    }
}
