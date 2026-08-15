import java.util.*;
import java.io.*;

public class EIMINDISTA_DIJSKTRA_VER2 {
    static final FastScanner SCANNER = new FastScanner();
    static final StringBuilder STRINGBUILDER = new StringBuilder();

    public static void main(String[] args) throws Exception {
        int nNodes = SCANNER.nextInt();
        int nEdges = SCANNER.nextInt();

        Node[] graph = createGraph(nNodes);
        connectGraph(nEdges, graph);

        dijsktra(graph[0]);

        for (Node node : graph) {
            if (node.id == 0) {
                continue;
            }

            if (node.distance == Long.MAX_VALUE) {
                STRINGBUILDER.append(-1).append(" ");
                continue;
            }

            STRINGBUILDER.append(node.distance).append(" ");
        }
        System.out.println(STRINGBUILDER.toString());
    }

    public static void dijsktra(Node root) {
        PriorityQueue<Node> pq = new PriorityQueue<>((a, b) -> Long.compare(a.distance, b.distance));
        root.distance = 0;
        pq.add(root);

        while (!pq.isEmpty()) {
            Node current = pq.poll();

            for (Edge edge : current.neighbours) {
                Node to = edge.to;
                long newDistance = current.distance + edge.weight;

                if (newDistance < to.distance) {
                    to.distance = newDistance;
                    to.prev = current;
                    pq.add(to);
                }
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
            Node u = graph[SCANNER.nextInt()];
            Node v = graph[SCANNER.nextInt()];
            long weight = SCANNER.nextLong();

            u.connect(new Edge(v, weight));
            v.connect(new Edge(u, weight));
        }
    }

    public static void appendVertex(int id) {
        STRINGBUILDER.append(id).append(" ");
    }

    static class Edge {
        Node to = null;
        long weight = 0;

        public Edge(Node endPoint, long weight) {
            this.to = endPoint;
            this.weight = weight;
        }
    }

    static class Node {
        int id;
        boolean visited = false;
        long distance = Long.MAX_VALUE;

        Node prev = null;

        List<Edge> neighbours = new ArrayList<>();

        public Node(int id) {
            this.id = id;
        }

        public void connect(Edge e) {
            neighbours.add(e);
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
