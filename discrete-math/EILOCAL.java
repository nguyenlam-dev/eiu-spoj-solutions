import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

class EILOCAL {
    // Idea: DFS -> next.distance += current.distance (root -> current) +
    // edge.weight (current -> next)
    // In short, it likes union.
    public static void main(String[] args) {
        int nVertices = reader.nextInt();
        Vertex[] directedGraph = readGraph(nVertices);
        connectEdges(nVertices - 1, directedGraph);
        Vertex root = directedGraph[0];

        // Find one side of longest length, which has longest length from root.
        maxLength = -1;
        maxVertex = null;
        root.lengthFromRoot = 0;
        DFS(root);

        Vertex u = maxVertex;
        int minIndex = maxVertex.id;

        resetGraph(directedGraph);

        // Find another side of longest length by finding from the side which was found.
        maxLength = -1;
        maxVertex = null;

        u.lengthFromRoot = 0;
        DFS(u);

        minIndex = Math.min(minIndex, maxVertex.id);

        printResult(minIndex, maxLength);
    }

    static Vertex[] readGraph(int nVertices) {
        Vertex[] graph = new Vertex[nVertices];
        for (int i = 0; i < nVertices; i++) {
            graph[i] = new Vertex(i);
        }
        return graph;
    }

    static void connectEdges(int nEdges, Vertex[] graph) {
        for (int i = 0; i < nEdges; i++) {
            Vertex u = graph[reader.nextInt()];
            Vertex v = graph[reader.nextInt()];
            int weight = reader.nextInt();
            u.connect(v, weight);
            v.connect(u, weight);
        }
    }

    static int maxLength = -1;
    static Vertex maxVertex = null;

    static void updateFarthestNode(Vertex vertex) {
        if (vertex.lengthFromRoot > maxLength) {
            maxLength = vertex.lengthFromRoot;
            maxVertex = vertex;
        } else if ((maxLength == vertex.lengthFromRoot) && (maxVertex != null) && (vertex.id < maxVertex.id)) {
            maxVertex = vertex;
        }
    }

    static void DFS(Vertex current) {
        current.visited = true;
        updateFarthestNode(current);

        for (Edge edge : current.edges) {
            Vertex next = edge.endVertex;
            if (!next.visited) {
                next.lengthFromRoot = current.lengthFromRoot + edge.weight;
                DFS(next);
            }
        }
    }

    static void resetGraph(Vertex[] graph) {
        for (Vertex vertex : graph) {
            vertex.visited = false;
            vertex.lengthFromRoot = 0;
        }
    }

    static void printResult(int minIndex, int longest) {
        System.out.print(minIndex + " " + longest);
    }

    static class Vertex {
        int id;
        int lengthFromRoot = 0;
        boolean visited = false;
        List<Edge> edges = new ArrayList<>();

        public Vertex(int id) {
            this.id = id;
        }

        void connect(Vertex endVertex, int weight) {
            Edge edge = new Edge(endVertex, weight);
            edges.add(edge);
        }
    }

    static class Edge {
        Vertex endVertex;
        int weight;

        public Edge(Vertex endVertex, int weight) {
            this.endVertex = endVertex;
            this.weight = weight;
        }

    }

    // Don't read below

    static InputReader reader = new InputReader();
    static StringBuilder sb = new StringBuilder();
    static Random rd = new Random();

    static class InputReader {
        private int BUFFER_SIZE = 1 << 16;
        private byte[] buffer = new byte[BUFFER_SIZE];
        private int bufferPointer = 0, bytesRead = 0;
        private InputStream rd;

        public InputReader() {
            this.rd = System.in;
        }

        private byte read() {
            if (bufferPointer == bytesRead) {
                bufferPointer = 0;
                try {
                    bytesRead = rd.read(buffer, bufferPointer, BUFFER_SIZE);
                } catch (IOException e) {
                    e.printStackTrace();
                }
                if (bytesRead == -1) {
                    return -1;
                }
            }
            return buffer[bufferPointer++];
        }

        public boolean hasNext() {
            int c = read();
            while (c <= ' ' && c != -1) {
                c = read();
            }
            if (c == -1) {
                return false;
            }
            bufferPointer--;
            return true;
        }

        public int nextInt() {
            int number = 0;
            int c = read();
            while (c <= ' ') {
                c = read();
            }
            boolean negative = (c == '-');
            if (negative) {
                c = read();
            }
            do {
                number = number * 10 + (c - '0');
                c = read();
            } while (c >= '0' && c <= '9');
            return negative ? -number : number;
        }

        public long nextLong() {
            long number = 0L;
            int c = read();
            while (c <= ' ') {
                c = read();
            }
            boolean negative = (c == '-');
            if (negative) {
                c = read();
            }
            do {
                number = number * 10 + (c - '0');
                c = read();
            } while (c >= '0' && c <= '9');
            return negative ? -number : number;
        }

        public String next() {
            int c = read();
            while (c <= ' ') {
                c = read();
            }
            StringBuilder t = new StringBuilder();
            do {
                t.append((char) c);
                c = read();
            } while (c > ' ');
            return t.toString();
        }

        public String nextLine() {
            int c = read();
            while (c == '\n' || c == '\r') {
                c = read();
            }
            StringBuilder t = new StringBuilder();
            while (c != '\n' && c != '\r' && c != -1) {
                t.append((char) c);
                c = read();
            }
            return t.toString();
        }

        public double nextDouble() {
            return Double.parseDouble(next());
        }

        public char nextChar() {
            int c = read();
            while (c <= ' ') {
                c = read();
            }
            return (char) c;
        }
    }
}
