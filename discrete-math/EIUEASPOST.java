import java.io.IOException;
import java.io.InputStream;

public class EIUEASPOST {
    static final FastScanner SCANNER = new FastScanner();
    static final StringBuilder STRINGBUILDER = new StringBuilder();

    public static void main(String[] args) throws Exception {
        int nNodes = SCANNER.nextInt();
        Node[] tree = createTree(nNodes);
        connectLeftRight(tree);

        postOrderTraversal(tree[1]);
        System.out.print(STRINGBUILDER.toString());
    }

    static void postOrderTraversal(Node node) {
        if (node == null) {
            return;
        }

        postOrderTraversal(node.left);
        postOrderTraversal(node.right);

        STRINGBUILDER.append(node.val).append(" ");
    }

    static Node[] createTree(int nNodes) {
        Node[] tree = new Node[nNodes + 1];
        for (int i = 1; i < tree.length; i++) {
            tree[i] = new Node(i);
        }
        return tree;
    }

    static void connectLeftRight(Node[] tree) throws IOException {
        for (int i = 1; i < tree.length; i++) {
            Node node = tree[i];

            int leftIndex = SCANNER.nextInt();
            int rightIndex = SCANNER.nextInt();

            Node left = leftIndex <= 0 ? null : tree[leftIndex];
            Node right = rightIndex <= 0 ? null : tree[rightIndex];

            node.left = left;
            node.right = right;
        }
    }

    static class Node {
        int val;
        Node left, right;

        public Node(int val) {
            this.val = val;
            left = null;
            right = null;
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
