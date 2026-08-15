import java.util.*;
import java.io.*;

public class EIUCIRCUIT_VER2 {
    static final FastScanner SCANNER = new FastScanner();
    static final StringBuilder STRINGBUILDER = new StringBuilder();

    public static void main(String[] args) throws Exception {
        int nVertices = SCANNER.nextInt();
        int nEdges = SCANNER.nextInt();

        Node[] graph = createGraph(nVertices);
        connectGraph(nEdges, graph);

        for (int i = 1; i < graph.length; i++) {
            Node root = graph[i];

            if (hasCycle) {
                break;
            }

            if (!root.visited) {
                DFS(root, null);
            }
        }

        if (hasCycle) {
            appendCycle();
        } else {
            STRINGBUILDER.append(-1);
        }

        System.out.print(STRINGBUILDER.toString());
    }

    private static boolean hasCycle = false;
    private static Node startCycle = null;
    private static Node endCycle = null;

    public static void DFS(Node current, Node parent) {
        current.visited = true;
        for (Node next : current.neighbours) {
            if (next == parent) {
                continue;
            }

            if (!next.visited) {
                next.parent = current;
                DFS(next, current);

                // Early terminate after a cycle is found deeper in recursion
                if (hasCycle) {
                    return;
                }
            } else {
                startCycle = next;
                endCycle = current;
                hasCycle = true;
                return;
            }
        }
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

            if (!u.isContains(v)) {
                u.connect(v);
                v.connect(u);
            }
        }
    }

    public static void appendCycle() {
        Node current = endCycle;
        List<Node> cycles = new ArrayList<>();

        while (current != startCycle) {
            cycles.add(current);
            current = current.parent;
        }

        cycles.add(current);

        for (int i = cycles.size() - 1; i >= 0; i--) {
            appendNode(cycles.get(i).id);
        }
    }

    public static void appendNode(int id) {
        STRINGBUILDER.append(id).append(" ");
    }

    static class Node {
        int id;
        boolean visited;
        Node parent;
        List<Node> neighbours;

        public Node(int id) {
            this.id = id;
            this.visited = false;
            this.parent = null;
            this.neighbours = new ArrayList<>();
        }

        public void connect(Node n) {
            neighbours.add(n);
        }

        public boolean isContains(Node n) {
            return neighbours.contains(n);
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
