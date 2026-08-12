import java.util.*;
import java.io.*;

// Note: affordable[i] is the maximum acceptable price PER PRODUCT,
// not the customer's total budget for buying all products in their subtree.

public class EIUMLMK2 {
    static final FastScanner SCANNER = new FastScanner();
    static final StringBuilder STRINGBUILDER = new StringBuilder();

    public static void main(String[] args) throws Exception {
        int nNodes = SCANNER.nextInt();
        int nEdges = nNodes - 1;

        Node[] graph = createGraph(nNodes);
        connectGraph(nEdges, graph);

        Node root = graph[0];
        long rootPrice = (long) (SCANNER.nextLong());

        if (root.affordable >= rootPrice) {
            DFS(root, rootPrice);
        }

        for (Node node : graph) {
            appendNode(node.needToUses);
        }

        System.out.print(STRINGBUILDER.toString());
    }

    public static int DFSCount(Node current) {
        current.visited = true;
        for (Node next : current.neighbours) {
            if (!next.visited) {
                current.subTree += DFSCount(next);
            }
        }
        return current.subTree;
    }

    public static void DFS(Node current, long currentPrice) {
        current.visited = true;
        current.needToUses++;

        long nextPrice = currentPrice * 110 / 100;

        for (Node next : current.neighbours) {
            if (!next.visited) {
                if (nextPrice <= next.affordable) {
                    DFS(next, nextPrice);
                } else {
                    current.needToUses += DFSCount(next);
                }
            }
        }
    }

    public static Node[] createGraph(int nNodes) throws IOException {
        Node[] graph = new Node[nNodes];

        for (int i = 0; i < graph.length; i++) {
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

        for (Node u : graph) {
            u.affordable = SCANNER.nextLong();
        }
    }

    public static void appendNode(int needToUses) {
        STRINGBUILDER.append(needToUses).append(" ");
    }

    static class Node {
        int id;
        int subTree = 1;
        int needToUses = 0;

        boolean visited = false;

        long affordable = 0;

        List<Node> neighbours = new ArrayList<>();

        public Node(int id) {
            this.id = id;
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
