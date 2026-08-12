import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

public class EIUDFSPATH2_ParentTracking {
    static final FastScanner SCANNER = new FastScanner();
    static final StringBuilder STRINGBUILDER = new StringBuilder();

    public static void main(String[] args) throws IOException {
        int nVertices = SCANNER.nextInt();
        int nEdges = SCANNER.nextInt();
        int nQueries = SCANNER.nextInt();

        Vertex[] graph = createGraph(nVertices);
        connectGraph(nEdges, graph);

        DFS(graph[0]);

        for (int i = 0; i < nQueries; i++) {
            solveQuery(graph);
        }

        System.out.print(STRINGBUILDER.toString());
    }

    public static Vertex[] createGraph(int nVertices) {
        Vertex[] graph = new Vertex[nVertices];

        for (int i = 0; i < graph.length; i++) {
            graph[i] = new Vertex(i);
        }

        return graph;
    }

    public static void connectGraph(int nEdges, Vertex[] graph) throws IOException {
        for (int i = 0; i < nEdges; i++) {
            Vertex u = graph[SCANNER.nextInt()];
            Vertex v = graph[SCANNER.nextInt()];

            if (!u.isContainNeighbour(v)) {
                u.connect(v);
                v.connect(u);
            }
        }
    }

    public static void solveQuery(Vertex[] graph) throws IOException {
        Vertex from = graph[0];
        Vertex to = graph[SCANNER.nextInt()];
        List<Vertex> path = new ArrayList<>();

        while (to != null) {
            path.add(to);
            if (to == from) {
                appendPath(path);
                STRINGBUILDER.append("\n");
                return;
            }
            to = to.parent;
        }

        STRINGBUILDER.append("-1").append("\n");
    }

    public static void DFS(Vertex current) {
        current.visited = true;
        current.sortNeighbours();
        for (Vertex next : current.neighbours) {
            if (!next.visited) {
                next.parent = current;
                DFS(next);
            }
        }
    }

    public static void appendPath(List<Vertex> path) {
        for (int i = path.size() - 1; i >= 0; i--) {
            STRINGBUILDER.append(path.get(i).id).append(" ");
        }
    }

    static class Vertex {
        int id;
        boolean visited;
        Vertex parent = null;
        List<Vertex> neighbours = new ArrayList<>();

        public Vertex(int id) {
            this.id = id;
        }

        public void connect(Vertex vertex) {
            neighbours.add(vertex);
        }

        public void sortNeighbours() {
            neighbours.sort((v1, v2) -> Integer.compare(v1.id, v2.id));
        }

        public boolean isContainNeighbour(Vertex v) {
            return neighbours.contains(v);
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
