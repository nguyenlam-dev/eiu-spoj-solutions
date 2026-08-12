import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// HANDSHAKING THEOREM: TOTAL DEGREE = 2|E|
public class EICONP3 {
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

    static int nVerticesInCC, totalDegree;
    static Vertex smallest;

    private static void traverseEachCC(Vertex[] graph) {
        for (Vertex vertex : graph) {
            if (!vertex.visited) {
                smallest = vertex;
                nVerticesInCC = 0;
                totalDegree = 0;

                DFS(vertex);
                appendBuilder();
            }
        }
    }

    public static void appendBuilder() {
        STRINGBUILDER.append(smallest.id).append(" ").append(nVerticesInCC)
                .append(" ").append(totalDegree / 2).append("\n");
    }

    public static void DFS(Vertex current) {
        current.visited = true;
        nVerticesInCC++;
        totalDegree += current.getNeighbourSize();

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

        public int getNeighbourSize() {
            return neighbours.size();
        }
    }
}
