import java.io.*;

public class EIKARY_DEGREECHECK_VER2 {
    static final FastScanner SCANNER = new FastScanner();

    public static void main(String[] args) throws Exception {
        int nVertices = SCANNER.nextInt();
        int kAry = SCANNER.nextInt();

        int[] degree = new int[nVertices];

        for (int i = 0; i < nVertices - 1; i++) {
            int u = SCANNER.nextInt();
            int v = SCANNER.nextInt();

            degree[u]++;
            degree[v]++;
        }

        System.out.print(isKAry(degree, kAry) ? "Yes" : "No");
    }

    public static boolean isKAry(int[] degree, int kAry) {
        for (int vertex = 0; vertex < degree.length; vertex++) {
            int maxDegree = vertex == 0 ? kAry : kAry + 1;

            if (degree[vertex] > maxDegree) {
                return false;
            }
        }

        return true;
    }

    static class FastScanner {
        private static final int BUFFER_SIZE = 1 << 16;

        private final InputStream input = System.in;
        private final byte[] buffer = new byte[BUFFER_SIZE];

        private int pointer = 0;
        private int length = 0;

        private int read() throws IOException {
            if (pointer >= length) {
                length = input.read(buffer);
                pointer = 0;

                if (length == -1) {
                    return -1;
                }
            }

            return buffer[pointer++];
        }

        int nextInt() throws IOException {
            int character;

            do {
                character = read();
            } while (character <= ' ' && character != -1);

            int sign = 1;

            if (character == '-') {
                sign = -1;
                character = read();
            }

            int value = 0;

            while (character >= '0' && character <= '9') {
                value = value * 10 + character - '0';
                character = read();
            }

            return value * sign;
        }
    }
}
