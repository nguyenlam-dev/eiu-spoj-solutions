import java.util.*;
import java.io.*;

public class EIUBFSPATH2 {
    static final FastScanner SCANNER = new FastScanner();
    static final StringBuilder STRINGBUILDER = new StringBuilder();

    public static void main(String[] args) throws Exception {
        int nVertices = SCANNER.nextInt();
        int nEdges = SCANNER.nextInt();
        int nQueries = SCANNER.nextInt();

        Vertex[] graph = createGraph(nVertices);
        connectGraph(nEdges, graph);

        Vertex root = graph[0];
        BFS(root);

        for (int i = 0; i < nQueries; i++) {
            Vertex target = graph[SCANNER.nextInt()];
            solveQuery(target);
        }

        System.out.println(STRINGBUILDER.toString());
    }

    public static void solveQuery(Vertex target) {
        if (!target.visited) {
            STRINGBUILDER.append(-1);
        } else {
            appendPath(target);
        }

        STRINGBUILDER.append("\n");
    }

    public static void appendPath(Vertex target) {
        List<Vertex> path = findPath(target);

        Vertex root = path.get(path.size() - 1);
        STRINGBUILDER.append(root.id);
        for (int i = path.size() - 2; i >= 0; i--) {
            Vertex current = path.get(i);
            STRINGBUILDER.append("->").append(current.id);
        }
    }

    public static List<Vertex> findPath(Vertex target) {
        List<Vertex> path = new ArrayList<>();
        Vertex current = target;

        while (current != null) {
            path.add(current);
            current = current.parent;
        }

        return path;
    }

    public static void BFS(Vertex root) {
        Queue<Vertex> vQueue = new ArrayDeque<>();
        root.visited = true;
        vQueue.add(root);

        while (!vQueue.isEmpty()) {
            Vertex current = vQueue.poll();
            current.sortNeighbours();

            for (Vertex next : current.neighbours) {
                if (!next.visited) {
                    next.visited = true;
                    next.parent = current;
                    vQueue.add(next);
                }
            }
        }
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

            u.connect(v);
            v.connect(u);
        }
    }


    static class Vertex {
        int id;
        boolean visited = false;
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
