import java.util.*;
import java.io.*;

public class EIUEULER_HIERHOLZER {
    static final FastScanner SCANNER = new FastScanner();
    static final StringBuilder STRINGBUILDER = new StringBuilder();

    public static void main(String[] args) throws Exception {
        int nVertices = SCANNER.nextInt();
        int nEdges = SCANNER.nextInt();

        Node[] graph = createGraph(nVertices);
        connectGraph(nEdges, graph);

        // Count odd-degree vertices
        int oddCount = 0;
        Node startNode = graph[0];

        for (Node node : graph) {
            if (node.degree() % 2 != 0) {
                oddCount++;
                startNode = node; // start from an odd-degree vertex (Euler path)
            }
        }

        // Eulerian circuit: 0 odd-degree vertices
        // Eulerian path:    2 odd-degree vertices
        // Otherwise: impossible
        if (oddCount != 0 && oddCount != 2) {
            STRINGBUILDER.append(-1);
            System.out.print(STRINGBUILDER);
            return;
        }

        hierholzer(startNode);
        System.out.print(STRINGBUILDER);
    }

    public static void hierholzer(Node start) {
        Deque<Node> stack = new ArrayDeque<>();
        List<Node> result = new ArrayList<>();

        stack.push(start);

        while (!stack.isEmpty()) {
            Node current = stack.peek();
            Edge nextEdge = current.getNextUnusedEdge();

            if (nextEdge != null) {
                // Mark both directions of this undirected edge as used
                nextEdge.used = true;
                nextEdge.reverse.used = true;
                stack.push(nextEdge.to);
            } else {
                // No more edges -> this node is done, add to result
                result.add(stack.pop());
            }
        }

        // Result is built in reverse order
        for (int i = result.size() - 1; i >= 0; i--) {
            STRINGBUILDER.append(result.get(i).id);
            if (i > 0) {
                STRINGBUILDER.append(" ");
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

            // Create a pair of reverse edges to track usage on both sides
            Edge uv = new Edge(v);
            Edge vu = new Edge(u);
            uv.reverse = vu;
            vu.reverse = uv;

            u.addEdge(uv);
            v.addEdge(vu);
        }
    }

    static class Node {
        int id;
        int edgePointer = 0; // points to next candidate edge (skip used ones)
        List<Edge> edges = new ArrayList<>();

        public Node(int id) {
            this.id = id;
        }

        public void addEdge(Edge edge) {
            edges.add(edge);
        }

        // Advance pointer past used edges, return next unused edge (or null)
        public Edge getNextUnusedEdge() {
            while (edgePointer < edges.size() && edges.get(edgePointer).used) {
                edgePointer++;
            }
            return edgePointer < edges.size() ? edges.get(edgePointer) : null;
        }

        public int degree() {
            return edges.size();
        }
    }

    static class Edge {
        Node to;
        boolean used = false;
        Edge reverse; // the paired reverse edge (for undirected graph)

        public Edge(Node to) {
            this.to = to;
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
