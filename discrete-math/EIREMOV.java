import java.util.*;
import java.io.*;

public class EIREMOV {
    static final FastScanner SCANNER = new FastScanner();
    static final StringBuilder STRINGBUILDER = new StringBuilder();

    public static void main(String[] args) throws Exception {
        int nVertices = SCANNER.nextInt();
        int nEdges = SCANNER.nextInt();
        int nQueries = SCANNER.nextInt();
        Node[] graph = createGraph(nVertices);
        connectGraph(nEdges, graph);

        // Some graphs have more than 1 connected component
        for (int i = 1; i < graph.length; i++) {
            if (!graph[i].visited) {
                DFS(graph[i], null);
            }
        }

        for (int i = 0; i < nQueries; i++) {
            int targetIndex = SCANNER.nextInt();
            doQuery(targetIndex, graph);
        }
        System.out.println(STRINGBUILDER.toString());
    }

    static int time = 0;

    public static void DFS(Node current, Node parent) {
        // Initialize
        current.visited = true;

        current.disc = time;
        current.low = time;
        time++;

        int children = 0;

        for (Node next : current.neighbours) {
            // Skip parent edge
            if (next == parent) {
                continue;
            }

            if (!next.visited) {
                children++;

                DFS(next, current);

                /*
                 * Update current.low using the lowest discovery time reachable from next's
                 * subtree.
                 */
                current.low = Math.min(current.low, next.low);

                /*
                 * Why next.low >= current.disc?
                 * This condition demonstrate that make sure current's children cannot reach
                 * any ancestor of current without going through current.
                 * It proves that current is articulation point.
                 *
                 * HOW ABOUT next.low < current.disc?
                 * If next.low < current.disc, then even if we delete current,
                 * the subtree of next can still reach an ancestor of current.
                 * Therefore, the number of connected components will not increase,
                 * which means current is not an articulation point because of this child.
                 */
                if (parent != null && next.low >= current.disc) {
                    current.isArticulation = true;
                }
            } else {
                // Exists an back edge, connecting current -> next
                current.low = Math.min(current.low, next.disc);
            }

        }

        /*
         * Root case:
         * A root is an articulation point if it has at least two DFS children.
         * Each DFS child represents a separate subtree that cannot reach another
         * child subtree without going through the root.
         *
         * Therefore, removing the root will increase the number of connected
         * components.
         */
        if (parent == null && children >= 2) {
            current.isArticulation = true;
        }
    }

    public static void doQuery(int targetIndex, Node[] graph) {
        Node node = graph[targetIndex];
        STRINGBUILDER.append(node.isArticulation ? "YES" : "NO").append("\n");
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

            if (!u.neighbours.contains(v)) {
                u.connect(v);
                v.connect(u);
            }
        }
    }

    public static void appendVertex(int id) {
        STRINGBUILDER.append(id).append(" ");
    }

    static class Node {
        int id, disc, low;
        boolean visited, isArticulation;
        List<Node> neighbours;

        public Node(int id) {
            this.id = id;
            this.disc = 0;
            this.low = 0;
            this.visited = false;
            this.isArticulation = false;
            neighbours = new ArrayList<>();
        }

        public void connect(Node node) {
            neighbours.add(node);
        }

        public boolean isContains(Node node) {
            return neighbours.contains(node);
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
