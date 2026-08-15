import java.util.*;
import java.io.*;

public class EIGREENCITY_DFS {
    static final FastScanner SCANNER = new FastScanner();
    static final StringBuilder STRINGBUILDER = new StringBuilder();

    public static void main(String[] args) throws Exception {
        int nNodes = SCANNER.nextInt();
        int nEdges = nNodes - 1;
        int rootId = SCANNER.nextInt();

        Node[] graph = createGraph(nNodes);
        connectGraph(nEdges, graph);

        // Count leaves for later inputs
        List<Node> leaves = new ArrayList<>();
        int nLeaves = 0;
        for (Node node : graph) {
            if (node.children == 0) {
                leaves.add(node);
                nLeaves++;
            }
        }

        for (int i = 0; i < nLeaves; i++) {
            Node leaf = graph[SCANNER.nextInt()];
            leaf.nTrees = SCANNER.nextInt();
        }

        Node root = graph[rootId];
        dfs(root);

        Arrays.sort(graph, (n1, n2) -> Integer.compare(n1.id, n2.id));

        for (Node node : graph) {
            appendVertex(node.id, node.nTrees);
        }

        System.out.print(STRINGBUILDER.toString().trim());
    }

    public static void dfs(Node current) {
        current.visited = true;
        for (Node next : current.neighbours) {
            if (!next.visited) {
                dfs(next);
                current.nTrees += next.nTrees;
            }
        }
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
            Node parent = graph[SCANNER.nextInt()];
            Node child = graph[SCANNER.nextInt()];

            parent.connect(child);
        }
    }

    public static void appendVertex(int id, int trees) {
        STRINGBUILDER.append(id).append(" ").append(trees).append("\n");
    }

    static class Node {
        int id;
        int children = 0;
        int nTrees = 0;
        boolean visited = false;

        List<Node> neighbours = new ArrayList<>();

        public Node(int id) {
            this.id = id;
        }

        public void connect(Node other) {
            neighbours.add(other);
            children++;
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
