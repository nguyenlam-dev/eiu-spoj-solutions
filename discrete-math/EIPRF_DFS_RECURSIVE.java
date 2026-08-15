import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class EIPRF_DFS_RECURSIVE {
    static final Scanner SCANNER = new Scanner(System.in);
    static final StringBuilder STRINGBUILDER = new StringBuilder();

    static boolean cycleFound;
    static Vertex cycleStart;
    static Vertex cycleEnd;

    public static void main(String[] args) {
        int nVertices = SCANNER.nextInt();
        int nEdges = SCANNER.nextInt();

        Vertex[] graph = createGraph(nVertices);
        connectGraph(nEdges, graph);

        DFS(graph[0]);
        appendResult();

        System.out.print(STRINGBUILDER);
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
        }
    }

    // Recursive DFS. visited marks a node forever once reached.
    // inPath marks a node only while it is an ancestor on the
    // current recursion branch; it is cleared again on the way
    // back out if no cycle was found through this branch.
    public static void DFS(Vertex current) {
        current.visited = true;
        current.inPath = true;

        for (Vertex next : current.neighbours) {
            if (cycleFound) {
                return;
            }

            if (next.inPath) {
                // next is an ancestor of current -> genuine back-edge -> cycle
                cycleStart = next;
                cycleEnd = current;
                cycleFound = true;
                return;
            }

            if (!next.visited) {
                next.parent = current;
                DFS(next);
            }
        }


        current.inPath = false;
    }

    public static void appendResult() {
        if (!cycleFound) {
            STRINGBUILDER.append("No cycle\n");
            return;
        }

        List<Integer> cycle = new ArrayList<>();
        Vertex current = cycleEnd;

        while (current != cycleStart) {
            cycle.add(current.id);
            current = current.parent;
        }
        cycle.add(cycleStart.id);

        Collections.reverse(cycle);

        for (int id : cycle) {
            STRINGBUILDER.append(id).append(" ");
        }
    }

    static class Vertex {
        int id;
        boolean visited;
        boolean inPath;
        Vertex parent;
        List<Vertex> neighbours = new ArrayList<>();

        public Vertex(int id) {
            this.id = id;
        }

        public void connect(Vertex vertex) {
            neighbours.add(vertex);
        }
    }
}
