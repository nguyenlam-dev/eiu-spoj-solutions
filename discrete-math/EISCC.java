import java.util.*;
import java.io.*;

public class EISCC {
    static final FastScanner SCANNER = new FastScanner();
    static final StringBuilder STRINGBUILDER = new StringBuilder();

    public static void main(String[] args) throws Exception {
        int nTestCases = SCANNER.nextInt();

        for (int i = 0; i < nTestCases; i++) {
            solveTestCase();
        }

        System.out.print(STRINGBUILDER.toString());
    }

    public static void solveTestCase() throws IOException {
        int nVertices = SCANNER.nextInt();
        int nEdges = nVertices - 1;

        Node[] graph = createGraph(nVertices);
        connectGraph(nEdges, graph);

        Node root = graph[1];
        BFS(root);

        STRINGBUILDER.append(findLowestLevelLeaf(graph)).append("\n");
    }

    /*
     * Since the graph is a tree:
     * - A non-root leaf has degree = 1.
     * - BFS from vertex 1 gives the level of every vertex.
     * - The answer is the minimum level among all leaf vertices.
     */
    public static void BFS(Node root) {
        Queue<Node> vQueue = new ArrayDeque<>();
        root.visited = true;

        vQueue.add(root);
        while (!vQueue.isEmpty()) {
            Node current = vQueue.poll();
            for (Node next : current.neighbours) {
                if (!next.visited) {
                    next.visited = true;
                    next.level = current.level + 1;
                    vQueue.add(next);
                }
            }
        }
    }

    public static int findLowestLevelLeaf(Node[] graph) {
        int lowestLevel = Integer.MAX_VALUE;
        for (int i = 2; i < graph.length; i++) {
            Node node = graph[i];

            if (node.degree == 1) {
                lowestLevel = Math.min(lowestLevel, node.level);
            }
        }
        return lowestLevel;
    }

    public static Node[] createGraph(int nVertices) {
        Node[] graph = new Node[nVertices + 1];

        for (int i = 1; i < graph.length; i++) {
            graph[i] = new Node(i);
        }

        return graph;
    }

    public static void connectGraph(int nEdges, Node[] graph) throws IOException {
        for (int i = 0; i < nEdges; i++) {
            Node u = graph[SCANNER.nextInt()];
            Node v = graph[SCANNER.nextInt()];

            u.connect(v);
            v.connect(u);
        }
    }

    public static void appendVertex(int id) {
        STRINGBUILDER.append(id).append(" ");
    }

    static class Node {
        int id, level, degree;
        boolean visited = false;
        List<Node> neighbours;

        public Node(int id) {
            this.id = id;
            this.level = 0;
            this.degree = 0;
            this.neighbours = new ArrayList<>();
        }

        public void connect(Node node) {
            this.degree++;
            neighbours.add(node);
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
