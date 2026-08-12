import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class EICONP1 {
    static final Scanner SCANNER = new Scanner(System.in);
    static final StringBuilder STRINGBUILDER = new StringBuilder();

    public static void main(String[] args) {
        int nVertices = SCANNER.nextInt();
        int nEdges = SCANNER.nextInt();

        Vertex[] graph = createGraph(nVertices);
        connectGraph(nEdges, graph);

        calculateNumberOfCC(graph);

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

    private static void calculateNumberOfCC(Vertex[] graph){
        for (Vertex vertex : graph) {
            if (!vertex.visited) {
                int nVerticesInComponent = 0;
                nVerticesInComponent = DFS(vertex, nVerticesInComponent);
                appendBuilder(vertex, nVerticesInComponent);
            }
        }
    }

    public static void appendBuilder(Vertex smallest, int nVerticesInComponent){
        STRINGBUILDER.append(smallest.id).append(" ").append(nVerticesInComponent).append("\n");
    }

    public static int DFS(Vertex current, int nVerticesInComponent) {
        current.visited = true;
        nVerticesInComponent++;

        for (Vertex next : current.neighbours) {
            if (!next.visited) {
                nVerticesInComponent = DFS(next, nVerticesInComponent);
            }
        }

        return nVerticesInComponent;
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
