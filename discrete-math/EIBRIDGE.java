import java.io.IOException;
import java.io.InputStream;
import java.util.*;

/*
 * Bridge condition is stricter than articulation point:
 *
 * Bridge: next.low > current.disc
 * - If next.low == current.disc, next's subtree can still reach current
 *   through a back edge, so removing (current, next) does not disconnect it.
 *
 * Articulation Point: next.low >= current.disc
 * - Even if next.low == current.disc, the subtree can only reach current,
 *   not any ancestor of current. Removing current still disconnects that subtree.
 */
public class EIBRIDGE {
    static final FastScanner SCANNER = new FastScanner();
    static final StringBuilder STRINGBUILDER = new StringBuilder();
    static int time = 0;
    static Set<Bridge> bridges = new HashSet<>();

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
            int targetUIndex = SCANNER.nextInt();
            int targetVIndex = SCANNER.nextInt();
            doQuery(targetUIndex, targetVIndex, graph);
        }
        System.out.println(STRINGBUILDER);
    }

    public static void DFS(Node current, Node parent) {
        // Initialize
        current.visited = true;

        current.disc = time;
        current.low = time;
        time++;

        for (Node next : current.neighbours) {
            // Skip parent edge
            if (next == parent) {
                continue;
            }

            if (!next.visited) {
                DFS(next, current);

                /*
                 * Update current.low using the lowest discovery time reachable from next's
                 * subtree.
                 */
                current.low = Math.min(current.low, next.low);

                if (next.low > current.disc) {
                    bridges.add(new Bridge(current, next));
                }
            } else {
                // Exists an back edge, connecting current -> next
                current.low = Math.min(current.low, next.disc);
            }

        }
    }

    public static void doQuery(int targetUIndex, int targetVIndex, Node[] graph) {
        Bridge target = new Bridge(
                graph[targetUIndex],
                graph[targetVIndex]);

        STRINGBUILDER
                .append(bridges.contains(target) ? "Y" : "N")
                .append("\n");
    }

    public static Node[] createGraph(int nVertices) {
        Node[] graph = new Node[nVertices];

        for (int i = 0; i < graph.length; i++) {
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

    static class Bridge {
        int u, v;

        public Bridge(Node u, Node v) {
            this.u = Math.min(u.id, v.id);
            this.v = Math.max(u.id, v.id);
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }

            if (!(obj instanceof Bridge other)) {
                return false;
            }

            return u == other.u && v == other.v;
        }

        @Override
        public int hashCode() {
            return Objects.hash(u, v);
        }
    }

    static class Node {
        int id, disc, low;
        boolean visited, isBridge;
        List<Node> neighbours;

        public Node(int id) {
            this.id = id;
            this.disc = 0;
            this.low = 0;
            this.visited = false;
            this.isBridge = false;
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
