import java.util.*;
import java.io.*;

public class TOPOORDER {
    static final FastScanner SCANNER = new FastScanner();
    static final StringBuilder STRINGBUILDER = new StringBuilder();

    public static void main(String[] args) throws Exception {
        int nVertices = SCANNER.nextInt();
        int nEdges = SCANNER.nextInt();

        Node[] graph = createGraph(nVertices);
        connectGraph(nEdges, graph);

        List<Node> topoList = Kahn(graph);

        for (Node node : topoList) {
            appendNode(node.id);
        }

        System.out.print(STRINGBUILDER.toString());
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

            u.connect(v);
        }
    }

    public static Queue<Node> zeroInDegreeNodes(Node[] graph) {
        Queue<Node> nodes = new ArrayDeque<>();
        for (Node node : graph) {
            if (node.inDegree == 0) {
                nodes.add(node);
            }
        }
        return nodes;
    }

    public static List<Node> Kahn(Node[] graph) {
        Queue<Node> queue = zeroInDegreeNodes(graph);
        List<Node> topoList = new ArrayList<>();

        while(!queue.isEmpty()) {
            Node node = queue.poll();
            topoList.add(node);
            for (Node next : node.neighbours) {
                next.inDegree--;
                if (next.inDegree == 0) {
                    queue.add(next);
                }
            }
        }

        return topoList;
    }

    public static void appendNode(int id) {
        STRINGBUILDER.append(id).append(" ");
    }

    static class Node {
        int id;
        int inDegree;
        boolean visited;
        List<Node> neighbours = new ArrayList<>();

        public Node(int id) {
            this.id = id;
            this.inDegree = 0;
            this.visited = false;
        }

        public void connect(Node node) {
            neighbours.add(node);
            node.inDegree++;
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
