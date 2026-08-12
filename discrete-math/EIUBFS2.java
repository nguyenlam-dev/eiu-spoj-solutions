import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.Scanner;

public class EIUBFS2 {
    static final Scanner SCANNER = new Scanner(System.in);
    static final StringBuilder STRINGBUILDER = new StringBuilder();

    public static void main(String[] args) throws Exception {
        int nVertices = SCANNER.nextInt();
        int nEdges = SCANNER.nextInt();

        Vertex[] graph = createGraph(nVertices);
        connectGraph(nEdges, graph);

        Vertex root = graph[0];
        BFS(root);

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

    public static void BFS(Vertex root) {
        Queue<Vertex> vQueue = new ArrayDeque<>();
        root.visited = true;
        appendVertex(root.id);
        vQueue.add(root);

        while (!vQueue.isEmpty()) {
            Vertex current = vQueue.poll();
            current.sortNeighbours();

            for (Vertex next : current.neighbours) {
                if (!next.visited) {
                    next.visited = true;
                    appendVertex(next.id);
                    vQueue.add(next);
                }
            }
        }
    }

    public static void appendVertex(int id) {
        STRINGBUILDER.append(id).append(" ");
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
