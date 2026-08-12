import java.util.*;
import java.io.*;

public class EIMAXHTR {
    static final FastScanner SCANNER = new FastScanner();
    static final StringBuilder STRINGBUILDER = new StringBuilder();

    public static void main(String[] args) throws Exception {
        int nVertices = SCANNER.nextInt();
        int nEdges = nVertices - 1;

        Vertex[] graph = createGraph(nVertices);
        connectGraph(nEdges, graph);

        maxHeight = -1;
        smallestVertex = null;

        DFS(graph[0], 0);

        Vertex farthestVertexFrom0 = smallestVertex;

        resetGraph(graph);
        
        maxHeight = -1;
        smallestVertex = null;

        DFS(farthestVertexFrom0, 0);

        if (farthestVertexFrom0.id < smallestVertex.id) {
            smallestVertex = farthestVertexFrom0;
        }

        System.out.print(smallestVertex.id + " " + maxHeight);
    }

    static int maxHeight;
    static Vertex smallestVertex;

    public static void DFS(Vertex current, int level) {
        current.visited = true;

        if (maxHeight < level || (maxHeight == level && (current.id < smallestVertex.id))) {
            maxHeight = level;
            smallestVertex = current;
        }

        for (Vertex next : current.neighbours) {
            if (!next.visited) {
                next.parent = current;
                DFS(next, level + 1);
            }
        }
    }

    public static void resetGraph(Vertex[] graph) {
        for (Vertex vertex : graph) {
            vertex.visited = false;
            vertex.parent = null;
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
        int height = 0;
        Vertex parent = null;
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
