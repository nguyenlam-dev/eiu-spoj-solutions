import java.util.*;
import java.io.*;

public class EIMINSPAN_PRIM {
    static final FastScanner SCANNER = new FastScanner();
    static final StringBuilder STRINGBUILDER = new StringBuilder();

    public static void main(String[] args) throws Exception {
        int nNodes = SCANNER.nextInt();
        int nEdges = SCANNER.nextInt();

        Node[] graph = createGraph(nNodes);
        connectGraph(nEdges, graph);

        long totalLength = prim(graph[0]);

        System.out.print(nVisited == nNodes ? totalLength : -1);
    }

    static int nVisited = 0;

    public static long prim(Node root) {
        PriorityQueue<Edge> priorityQueue = new PriorityQueue<>(Comparator.comparingLong(e -> e.weight));
        Edge rootEdge = new Edge(root, 0);

        priorityQueue.add(rootEdge);

        long totalLength = 0;

        while (!priorityQueue.isEmpty()) {
            Edge currentEdge = priorityQueue.poll();
            Node currentNode = currentEdge.endPoint;
            long currentWeight = currentEdge.weight;

            if (currentNode.visited) {
                continue;
            }

            totalLength += currentWeight;
            currentNode.visited = true;
            nVisited++;

            for (Edge nextEdge : currentNode.neighbours) {
                Node nextNode = nextEdge.endPoint;
                if (!nextNode.visited) {
                    priorityQueue.add(nextEdge);
                }
            }
        }

        return totalLength;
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

    static class Node {
        int id;
        boolean visited = false;

        List<Edge> neighbours = new ArrayList<>();

        public Node(int id) {
            this.id = id;
        }

        public void connect(Edge edge) {
            neighbours.add(edge);
        }

    }

    static class Edge {
        Node endPoint;
        long weight;

        public Edge(Node to, long weight) {
            this.endPoint = to;
            this.weight = weight;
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
