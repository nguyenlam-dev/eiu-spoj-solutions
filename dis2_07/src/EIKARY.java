import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

class EIKARY {
    public static void main(String[] args) {
        int nVertices = reader.nextInt();
        int mAry = reader.nextInt();

        Vertex[] undirectedGraph = readGraph(nVertices);
        Vertex root = undirectedGraph[0];
        connectEdges(nVertices - 1, undirectedGraph);

        if (isRootMAry(root, mAry) && isTheRestMary(undirectedGraph, mAry)) {
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }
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
            u.connect(v);
            v.connect(u);
        }
    }

    static boolean isRootMAry(Vertex root, int mAry) {
        return root.adjVertices.size() <= mAry;
    }

    static boolean isTheRestMary(Vertex[] graph, int mAry) {
        for (Vertex v : graph) {
            if (v.adjVertices.size() > mAry + 1) {
                return false;
            }
        }
        return true;
    }

    static void print() {
        System.out.println(sb);
    }

    static class Vertex {
        int id;
        List<Vertex> adjVertices = new ArrayList<>();

        public Vertex(int id) {
            this.id = id;
        }

        void connect(Vertex v) {
            adjVertices.add(v);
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
