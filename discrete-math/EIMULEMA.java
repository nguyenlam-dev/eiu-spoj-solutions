import java.util.*;
import java.io.*;

public class EIMULEMA {
    static final FastScanner SCANNER = new FastScanner();
    static final StringBuilder STRINGBUILDER = new StringBuilder();

    public static void main(String[] args) throws Exception {
        int nNodes = SCANNER.nextInt();
        int nEdges = nNodes - 1;

        Node[] graph = createGraph(nNodes);
        connectGraph(nEdges, graph);

        Node root = graph[0];
        DFS(root);

        for (Node node : graph) {
            appendNode(node.id, node.commission);
        }

        System.out.print(STRINGBUILDER.toString());
    }

    public static long DFS(Node current) {
        current.visited = true;
        current.commission = (long) Math.floor(current.revenue * 0.15);

        // Because this is a tree, so no worry about loop -> no need to check visited
        for (Node next : current.neighbours) {
            current.commission += DFS(next) / 2;
        }

        return current.commission;
    }

    public static Node[] createGraph(int nVertices) throws IOException {
        Node[] graph = new Node[nVertices];

        for (int i = 0; i < graph.length; i++) {
            graph[i] = new Node(i, SCANNER.nextDouble());
        }

        return graph;
    }

    public static void connectGraph(int nEdges, Node[] graph) throws IOException {
        for (int i = 0; i < nEdges; i++) {
            Node u = graph[SCANNER.nextInt()];
            Node v = graph[SCANNER.nextInt()];

            u.connect(v);
        }
    }

    public static void appendNode(int id, long commission) {
        STRINGBUILDER.append(id).append(" ").append(commission).append("\n");
    }

    static class Node {
        int id;
        boolean visited = false;

        double revenue;
        long commission;

        List<Node> neighbours = new ArrayList<>();

        public Node(int id, double revenue) {
            this.id = id;
            this.revenue = revenue;
        }

        public void connect(Node node) {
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

        double nextDouble() throws IOException {
            return Double.parseDouble(next());
        }
    }
}
