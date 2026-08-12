import java.util.*;
import java.io.*;

public class WTRABS {
    static final FastScanner SCANNER = new FastScanner();
    static final StringBuilder STRINGBUILDER = new StringBuilder();

    public static void main(String[] args) throws Exception {
        int nVertices = SCANNER.nextInt();
        int nEdges = nVertices - 1;

        Vertex[] graph = createGraph(nVertices);
        connectGraph(nEdges, graph);

        Vertex root = graph[0];
        BFS(root);

        for (Vertex vertex : graph) {
            if (vertex.waterAmount > 0) {
                STRINGBUILDER.append(vertex.id).append(" ").append(vertex.waterAmount)
                        .append("\n");
            }
        }

        System.out.println(STRINGBUILDER.toString());
    }

    public static void BFS(Vertex root) {
        Queue<Vertex> vQueue = new ArrayDeque<>();
        root.visited = true;
        vQueue.add(root);

        while (!vQueue.isEmpty()) {
            Vertex current = vQueue.poll();
            if (current.getNeighboursSize() > 0) {
                current.pourWater();
            }
            for (Vertex next : current.neighbours) {
                if (!next.visited) {
                    next.visited = true;
                    vQueue.add(next);
                }
            }
        }
    }

    public static Vertex[] createGraph(int nVertices) throws IOException {
        Vertex[] graph = new Vertex[nVertices];

        for (int i = 0; i < graph.length; i++) {
            graph[i] = new Vertex(i, SCANNER.nextDouble());
        }

        return graph;
    }

    public static void connectGraph(int nEdges, Vertex[] graph) throws IOException {
        for (int i = 0; i < nEdges; i++) {
            Vertex u = graph[SCANNER.nextInt()];
            Vertex v = graph[SCANNER.nextInt()];

            v.connect(u);
        }
    }

    static class Vertex {
        int id;
        boolean visited = false;
        double waterAmount;
        List<Vertex> neighbours = new ArrayList<>();

        public Vertex(int id, double waterAmount) {
            this.id = id;
            this.waterAmount = waterAmount;
        }

        public void connect(Vertex vertex) {
            neighbours.add(vertex);
        }

        public void pourWater() {
            double dividedWater = waterAmount / getNeighboursSize();

            for (Vertex neighbour : neighbours) {
                neighbour.waterAmount += dividedWater;
            }

            waterAmount = 0;
        }

        public int getNeighboursSize() {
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

        double nextDouble() throws IOException {
            return Double.parseDouble(next());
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
