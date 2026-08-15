import java.util.*;
import java.io.*;

public class EIUWBT {
    static final FastScanner SCANNER = new FastScanner();
    static final StringBuilder STRINGBUILDER = new StringBuilder();

    public static void main(String[] args) throws Exception {
        int nNodes = SCANNER.nextInt();
        int nEdges = nNodes - 1;

        Node[] graph = createGraph(nNodes);
        connectGraph(nEdges, graph);

        Node root = graph[1];
        DFS_postOrder(root, null);

        long totalWeight = root.subTreeSum;

        long minDiff = Long.MAX_VALUE;
        Node bestNode = null;
        long bestTW1 = -1;
        long bestTW2 = -1;

        for (int i = 1; i < graph.length; i++) {
            Node node = graph[i];

            if (node.getDegree() != 2) {
                continue;
            }

            Node neighbour1 = node.neighbours.get(0);
            Node neighbour2 = node.neighbours.get(1);

            long tw1 = getBranchWeight(node, neighbour1, totalWeight);
            long tw2 = getBranchWeight(node, neighbour2, totalWeight);

            long diff = Math.abs(tw1 - tw2);

            if (bestNode == null || diff < minDiff || (diff == minDiff && node.id < bestNode.id)) {
                minDiff = diff;
                bestNode = node;
                bestTW1 = Math.min(tw1, tw2);
                bestTW2 = Math.max(tw1, tw2);
            }
        }

        if (bestNode == null) {
            System.out.print("-1");
        } else {
            System.out.print(bestNode.id + " " + bestTW1 + " " + bestTW2);
        }
    }

    public static long getBranchWeight(Node u, Node v, long totalWeight) {
        if (v.parent == u) {
            return v.subTreeSum;
        } else {
            return totalWeight - u.subTreeSum;
        }
    }

    public static void DFS_postOrder(Node current, Node parent) {
        current.parent = parent;
        current.subTreeSum = current.weight;

        for (Node next : current.neighbours) {
            if (next == parent) {
                continue;
            }

            DFS_postOrder(next, current);
            current.subTreeSum += next.subTreeSum;
        }
    }

    public static Node[] createGraph(int nVertices) throws IOException {
        Node[] graph = new Node[nVertices + 1];

        for (int i = 1; i < graph.length; i++) {
            graph[i] = new Node(i, SCANNER.nextLong());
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
    }


    static class Node {
        int id;

        long weight;
        long subTreeSum = 0;

        Node parent = null;
        List<Node> neighbours = new ArrayList<>();

        public Node(int id, long weight) {
            this.id = id;
            this.weight = weight;
        }

        public void connect(Node vertex) {
            neighbours.add(vertex);
        }

        public boolean isContains(Node n) {
            return neighbours.contains(n);
        }

        public int getDegree() {
            return neighbours.size();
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
