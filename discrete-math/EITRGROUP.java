import java.util.*;
import java.io.*;

/*
    A Directed Acyclic Graph (DAG) is a directed graph with no directed cycle.
    A general DAG can have:
    - Multiple vertices with in-degree = 0.
    - A vertex with multiple direct parents.
    - Multiple different paths leading to the same vertex.

    This problem is a special case of a DAG: a directed rooted tree.
    - There is exactly one root: the director. (MOST IMPORTANT)
    - The director has in-degree = 0.
    - Every other employee has exactly one direct manager.
    - Therefore, each employee has only one path from the director.

    Solution:
    1. Find the director whose in-degree is 0.
    2. Use BFS or DFS to calculate the level of each employee.
    3. Employees on the same level can be placed in the same group.
    4. The maximum level is the minimum number of required groups.
 */
public class EITRGROUP {
    static final FastScanner SCANNER = new FastScanner();
    static final StringBuilder STRINGBUILDER = new StringBuilder();

    public static void main(String[] args) throws Exception {
        int nVertices = SCANNER.nextInt();
        int nEdges = SCANNER.nextInt();

        Vertex[] graph = createGraph(nVertices);
        connectGraph(nEdges, graph);

        Vertex root = findRoot(graph);
        BFS(root);

        System.out.print(numberOfGroups);
    }

    public static Vertex findRoot(Vertex[] graph) {
        Vertex root = null;
        for (Vertex vertex : graph) {
            if (vertex.inDegree == 0) {
                root = vertex;
            }
        }
        return root;
    }

    static int numberOfGroups = -1;

    public static void BFS(Vertex root) {
        Queue<Vertex> vQueue = new ArrayDeque<>();
        root.visited = true;
        root.level = 1;
        vQueue.add(root);

        while (!vQueue.isEmpty()) {
            Vertex current = vQueue.poll();

            if (numberOfGroups < current.level) {
                numberOfGroups = current.level;
            }

            for (Vertex next : current.neighbours) {
                if (!next.visited) {
                    next.visited = true;
                    next.level = current.level + 1;
                    vQueue.add(next);
                }
            }
        }
    }

    public static Vertex[] createGraph(int nVertices) {
        Vertex[] graph = new Vertex[nVertices];

        for (int i = 0; i < graph.length; i++) {
            graph[i] = new Vertex(i);
        }

        return graph;
    }

    public static void connectGraph(int nEdges, Vertex[] graph) throws IOException {
        for (int i = 0; i < nEdges; i++) {
            Vertex u = graph[SCANNER.nextInt()];
            Vertex v = graph[SCANNER.nextInt()];

            u.connect(v);
        }
    }

    public static void appendVertex(int id) {
        STRINGBUILDER.append(id).append(" ");
    }

    static class Vertex {
        int id;
        int inDegree = 0;
        int level;
        boolean visited = false;
        List<Vertex> neighbours = new ArrayList<>();

        public Vertex(int id) {
            this.id = id;
        }

        public void connect(Vertex vertex) {
            neighbours.add(vertex);
            vertex.inDegree++;
        }

        public void sortNeighbours() {
            neighbours.sort((v1, v2) -> Integer.compare(v1.id, v2.id));
        }
    }

    static class FastScanner {
        private static final int BUFFER_SIZE = 1 << 16;

        private final InputStream in;
        private final byte[] buffer = new byte[BUFFER_SIZE];

        private int pointer = 0;
        private int length = 0;

        FastScanner() {
            this(System.in);
        }

        FastScanner(InputStream in) {
            this.in = in;
        }

        private int read() throws IOException {
            if (pointer >= length) {
                length = in.read(buffer);
                pointer = 0;

                if (length == -1) {
                    return -1;
                }
            }

            return buffer[pointer++];
        }

        int nextInt() throws IOException {
            int c;

            do {
                c = read();
            } while (c <= ' ' && c != -1);

            int sign = 1;

            if (c == '-') {
                sign = -1;
                c = read();
            }

            int value = 0;

            while (c > ' ') {
                value = value * 10 + (c - '0');
                c = read();
            }

            return value * sign;
        }

        long nextLong() throws IOException {
            int c;

            do {
                c = read();
            } while (c <= ' ' && c != -1);

            int sign = 1;

            if (c == '-') {
                sign = -1;
                c = read();
            }

            long value = 0;

            while (c > ' ') {
                value = value * 10 + (c - '0');
                c = read();
            }

            return sign == 1 ? value : -value;
        }

        String next() throws IOException {
            int c;

            do {
                c = read();
            } while (c <= ' ' && c != -1);

            StringBuilder result = new StringBuilder();

            while (c > ' ') {
                result.append((char) c);
                c = read();
            }

            return result.toString();
        }
    }
}
