import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.List;
import java.util.Scanner;

public class EIPRF_DFS_ITERATIVE {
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

        dfsIterative(graph[0]);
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

            // Directed: a signboard only points one way.
            u.connect(v);
        }
    }

    // Same visited / inPath / parent idea as the recursive version.
    // The call stack is replaced by vStack. Each vertex remembers
    // nextIndex, the neighbour it should try next, which plays the
    // role of "where the recursive call had gotten to" for that frame.
    public static void dfsIterative(Vertex root) {
        Deque<Vertex> vStack = new ArrayDeque<>();

        root.visited = true;
        root.inPath = true;
        vStack.push(root);

        while (!vStack.isEmpty()) {
            Vertex current = vStack.peek();

            if (current.nextIndex < current.neighbours.size()) {
                Vertex next = current.neighbours.get(current.nextIndex);
                current.nextIndex++;

                if (next.inPath) {
                    // next is an ancestor still on the stack -> back-edge -> cycle
                    cycleStart = next;
                    cycleEnd = current;
                    cycleFound = true;
                    return;
                }

                if (!next.visited) {
                    next.visited = true;
                    next.inPath = true;
                    next.parent = current;
                    vStack.push(next);
                }
                // next.visited && !next.inPath -> cross-edge, already
                // finished elsewhere, not a cycle, skip it.
            } else {
                // All neighbours of current tried, no cycle through it:
                // this side of the DFS is done, pop it like a return.
                current.inPath = false;
                vStack.pop();
            }
        }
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
        STRINGBUILDER.append(cycleStart.id).append("\n");
    }

    static class Vertex {
        int id;
        boolean visited;
        boolean inPath;
        int nextIndex;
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
