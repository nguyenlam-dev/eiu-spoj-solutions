import java.util.*;
import java.io.*;

// DSU: Disjoint Set Union
public class EICHTTRE_DSU {
    static final FastScanner SCANNER = new FastScanner();
    static final StringBuilder STRINGBUILDER = new StringBuilder();

    public static void main(String[] args) throws Exception {
        int nTestCases = SCANNER.nextInt();

        for (int i = 0; i < nTestCases; i++) {
            solveTestCase();
        }

        System.out.print(STRINGBUILDER.toString());
    }

    public static void solveTestCase() throws IOException {
        int nVertices = SCANNER.nextInt();
        int nEdges = SCANNER.nextInt();

        boolean result = isTree(nVertices, nEdges);
        appendResult(result);
    }

    public static boolean isTree(int nVertices, int nEdges) throws IOException {
        int[] parents = new int[nVertices];
        Arrays.fill(parents, -1);

        int nComponents = nVertices;

        for (int i = 0; i < nEdges; i++) {
            int u = SCANNER.nextInt();
            int v = SCANNER.nextInt();

            if (union(parents, u, v)) {
                nComponents--;
            }
        }

        /*
         * Tree has:
         * Number of Vertices: V, Number of Edges: V - 1
         * and is a connected component (No Cycle)
         */
        return (nEdges == nVertices - 1) && nComponents == 1;
    }

    public static boolean union(int[] parents, int u, int v) {

        int rootU = find(parents, u);
        int rootV = find(parents, v);

        if (rootU != rootV) {
            parents[rootU] = rootV;
            return true;
        }
        return false;
    }

    public static int find(int[] parents, int current) {
        // Base case: current is the root of its set
        if (parents[current] < 0) {
            return current;
        }

        // Recursively find the root through the current parent
        int directParent = parents[current];
        int root = find(parents, directParent);

        /*
         * Path Compression: current will point directly to root
         * In future, complexity will be reduced - O(α(n))
         */
        parents[current] = root;

        return root;
    }

    public static void appendResult(boolean isTree) {
        STRINGBUILDER.append(isTree ? "YES\n" : "NO\n");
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
