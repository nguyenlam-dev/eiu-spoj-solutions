    import java.util.*;
    import java.io.*;

    /*
    * Find the diameter of a weighted tree.
    *
    * Brute force:
    * - Run DFS from every vertex and find the longest distance.
    * - Each DFS takes O(V), so total complexity is O(V^2).
    *
    * Two-DFS approach:
    * 1. Run DFS from any vertex to find a farthest vertex A.
    * 2. Run DFS again from A to find a farthest vertex B.
    * 3. The path A -> B is a diameter of the tree.
    *
    * Since a tree has V - 1 edges, each DFS takes O(V).
    * Total complexity: O(V).
    */

    public class EILOCALA {
        static final FastScanner SCANNER = new FastScanner();
        static final StringBuilder STRINGBUILDER = new StringBuilder();

        public static long longest;
        public static Node farthestNode;

        public static void main(String[] args) throws Exception {
            int nVertices = SCANNER.nextInt();
            int nEdges = nVertices - 1;

            Node[] graph = createGraph(nVertices);
            connectGraph(nEdges, graph);

            longest = 0;
            farthestNode = null;

            // First-DFS
            Node root = graph[0];
            DFS(root);
            Node firstEnd = farthestNode;

            // Remember to reset graph: visited and length from root
            resetGraph(graph);

            // Second-DFS
            longest = 0;
            farthestNode = null;
            DFS(firstEnd);
            Node secondEnd = farthestNode;

            // At this time, we know that we already found the diameter of the tree, so we just compare 2 endpoints
            Node result = firstEnd.id < secondEnd.id ? firstEnd : secondEnd;

            System.out.print(result.id + " " + longest);
        }

        public static void DFS(Node current) {
            current.visited = true;

            // The farthest and smallest node condition
            if (farthestNode == null || longest < current.lengthFromRoot
                    || longest == current.lengthFromRoot && farthestNode.id > current.id) {
                farthestNode = current;
                longest = current.lengthFromRoot;
            }

            for (Edge edge : current.neighbours) {
                Node next = edge.to;

                if (!next.visited) {
                    next.lengthFromRoot = current.lengthFromRoot + edge.weight;
                    DFS(next);
                }
            }
        }

        public static void resetGraph(Node[] graph) {
            for (Node node : graph) {
                node.visited = false;
                node.lengthFromRoot = 0;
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

                u.connect(v, weight);
                v.connect(u, weight);
            }
        }

        public static void appendVertex(int id) {
            STRINGBUILDER.append(id).append(" ");
        }

        static class Node {
            int id;
            boolean visited;
            long lengthFromRoot;
            List<Edge> neighbours;

            public Node(int id) {
                this.id = id;
                this.visited = false;
                this.lengthFromRoot = 0;
                this.neighbours = new ArrayList<>();
            }

            public void connect(Node to, long weight) {
                neighbours.add(new Edge(to, weight));
            }
        }

        static class Edge {
            Node to;
            long weight;

            public Edge(Node to, long weight) {
                this.to = to;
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
