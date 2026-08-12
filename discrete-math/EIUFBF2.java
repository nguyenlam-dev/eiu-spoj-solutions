import java.io.BufferedInputStream;
import java.util.ArrayList;
import java.util.List;

public class EIUFBF2 {
    static final FastScanner SCANNER = new FastScanner();
    static final StringBuilder STRINGBUILDER = new StringBuilder();

    public static void main(String[] args) {
        int nVertices = SCANNER.nextInt();
        int nEdges = SCANNER.nextInt();

        Vertex[] graph = createGraph(nVertices);
        connectGraph(nEdges, graph);

        traverseEachCC(graph);
        appendVertices(graph);
        System.out.print(STRINGBUILDER);
    }

    public static Vertex[] createGraph(int nVertices) {
        Vertex[] graph = new Vertex[nVertices];

        for (int i = 0; i < graph.length; i++) {
            graph[i] = new Vertex(i + 1, SCANNER.next());
        }

        return graph;
    }

    public static void connectGraph(int nEdges, Vertex[] graph) {
        for (int i = 0; i < nEdges; i++) {
            Vertex u = graph[SCANNER.nextInt() - 1];
            Vertex v = graph[SCANNER.nextInt() - 1];

            u.connect(v);
            v.connect(u);
        }
    }

    static ConnectedComponent connectedComponent;

    public static void traverseEachCC(Vertex[] graph) {
        for (Vertex vertex : graph) {
            if (!vertex.visited) {
                connectedComponent = new ConnectedComponent();
                DFS(vertex);
                updateVerticesInCC();
            }
        }
    }

    public static void updateVerticesInCC() {
        for (Vertex vertex : connectedComponent.vertices) {
            vertex.nMalesInCC = connectedComponent.nMales;
            vertex.nFemalesInCC = connectedComponent.nFemales;
        }
    }

    public static void appendVertices(Vertex[] graph) {
        for (Vertex vertex : graph) {
            STRINGBUILDER.append(vertex.id).append(" ")
                    .append(vertex.nMalesInCC).append(" ")
                    .append(vertex.nFemalesInCC).append("\n");
        }
    }

    public static void DFS(Vertex current) {
        current.visited = true;
        connectedComponent.vertices.add(current);

        if (current.isMale()) {
            connectedComponent.nMales++;
        } else {
            connectedComponent.nFemales++;
        }

        for (Vertex next : current.neighbours) {
            if (!next.visited) {
                DFS(next);
            }
        }
    }

    static class ConnectedComponent {
        int nMales = 0;
        int nFemales = 0;
        List<Vertex> vertices = new ArrayList<>();
    }

    static class Vertex {
        int id;
        boolean visited;
        String gender;
        int nMalesInCC;
        int nFemalesInCC;
        List<Vertex> neighbours = new ArrayList<>();

        public Vertex(int id, String gender) {
            this.id = id;
            this.gender = gender;
        }

        public void connect(Vertex vertex) {
            neighbours.add(vertex);
        }

        public boolean isMale() {
            return gender.equalsIgnoreCase("Nam");
        }
    }

    static class FastScanner {
        private final BufferedInputStream input = new BufferedInputStream(System.in);
        private final byte[] buffer = new byte[1 << 16];
        private int pointer = 0;
        private int length = 0;

        private int read() {
            if (pointer >= length) {
                try {
                    length = input.read(buffer);
                    pointer = 0;
                } catch (Exception e) {
                    return -1;
                }
            }

            if (length <= 0) {
                return -1;
            }

            return buffer[pointer++];
        }

        public int nextInt() {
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
                value = value * 10 + c - '0';
                c = read();
            }

            return value * sign;
        }

        public String next() {
            int c;
            do {
                c = read();
            } while (c <= ' ' && c != -1);

            StringBuilder builder = new StringBuilder();
            while (c > ' ') {
                builder.append((char) c);
                c = read();
            }

            return builder.toString();
        }
    }
}
