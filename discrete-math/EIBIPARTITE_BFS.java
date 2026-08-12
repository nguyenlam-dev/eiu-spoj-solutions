import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

public class EIBIPARTITE_BFS {
    static final FastScanner SCANNER = new FastScanner();
    static final StringBuilder STRINGBUILDER = new StringBuilder();

    public static void main(String[] args) throws IOException{
        int nTests = SCANNER.nextInt();

        for (int t = 0; t < nTests; t++) {
            solveTestCase();
        }

        System.out.print(STRINGBUILDER);
    }

    public static void solveTestCase() throws IOException{
        int nVertices = SCANNER.nextInt();
        int nEdges = SCANNER.nextInt();

        Vertex[] graph = createGraph(nVertices);
        connectGraph(nEdges, graph);

        appendResult(isBipartiteGraph(graph));
    }

    public static boolean isBipartiteGraph(Vertex[] graph) {
        for (Vertex v : graph) {
            if (!v.visited && !BFS(v)) {
                return false;
            }
        }
        return true;
    }

    public static boolean BFS(Vertex root) {
        Queue<Vertex> vQueue = new ArrayDeque<>();

        root.visited = true;
        root.color = 0;

        vQueue.add(root);

        while(!vQueue.isEmpty()) {
            Vertex current = vQueue.poll();
            for (Vertex next : current.neighbours) {
                if (!next.visited) {
                    next.visited = true;
                    next.color = 1 - current.color;
                    vQueue.add(next);
                } else if (next.color == current.color) {
                    return false;
                }
            }
        }

        return true;
    }

    public static void appendResult(boolean isBipartite) {
        STRINGBUILDER.append(isBipartite ? "Yes" : "No").append("\n");
    }

    public static Vertex[] createGraph(int nVertices) {
        Vertex[] graph = new Vertex[nVertices];

        for (int i = 0; i < graph.length; i++) {
            graph[i] = new Vertex(i);
        }

        return graph;
    }

    public static void connectGraph(int nEdges, Vertex[] graph) throws IOException{
        for (int i = 0; i < nEdges; i++) {
            Vertex u = graph[SCANNER.nextInt()];
            Vertex v = graph[SCANNER.nextInt()];

            u.connect(v);
            v.connect(u);
        }
    }

    static class Vertex {
        int id;
        boolean visited;
        int color;
        List<Vertex> neighbours = new ArrayList<>();

        public Vertex(int id) {
            this.id = id;
        }

        public void connect(Vertex vertex) {
            neighbours.add(vertex);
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
