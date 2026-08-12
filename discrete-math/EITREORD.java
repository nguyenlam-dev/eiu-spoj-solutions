import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class EITREORD {
    static final FastScanner SCANNER = new FastScanner();
    static final StringBuilder STRINGBUILDER = new StringBuilder();

    public static void main(String[] args) throws Exception {
        int nVertices = SCANNER.nextInt();

        // ROOT - LEFT - RIGHT
        int[] preOrder = inputGraph(nVertices);

        // LEFT - ROOT - RIGHT
        int[] inOrder = inputGraph(nVertices);

        // Build Tree
        Node root = buildTree(preOrder, inOrder);

        // Post Order Traversal after establishing tree
        List<Node> postOrder = new ArrayList<>();
        postOrderTraversal(root, postOrder);

        appendPO(postOrder);
        System.out.print(STRINGBUILDER.toString());
    }

    static void appendPO(List<Node> postOrder) {
        for (Node node : postOrder) {
            STRINGBUILDER.append(node.val).append(" ");
        }
    }

    public static Node buildTree(int[] preOrder, int[] inOrder) {
        /*
         * Why use int[]?
         *
         * Java is always pass-by-value.
         *
         * If we use int, each recursive call receives a copy of the primitive value,
         * so changing it does not affect other recursive calls.
         *
         * If we use int[], each recursive call receives a copy of the reference,
         * but all references point to the same array object in heap memory.
         * Therefore, changing preIndex[0] is visible to all recursive calls.
         *
         * In short:
         * int -> each call has its own copied value.
         * int[] -> all calls can modify the same array object.
         *
         * For more information:
         * https://shareprogramming.net/co-che-pass-by-value-va-pass-by-reference-trong-
         * java/
         *
         * Another approach: global variable
         */
        int[] preIndex = { 0 };

        HashMap<Integer, Integer> inOrderIndex = new HashMap<>();

        for (int i = 0; i < inOrder.length; i++) {
            inOrderIndex.put(inOrder[i], i);
        }

        Node root = buildTreeRecur(inOrder, preOrder, preIndex, 0, preOrder.length - 1, inOrderIndex);
        return root;
    }

    public static Node buildTreeRecur(int[] inOrder, int[] preOrder, int[] preIndex, int left, int right, HashMap<Integer, Integer> inOrderIndex) {
        // If array is empty, return null
        if (left > right) {
            return null;
        }

        // Assign root value, then increment to know the next root in preorder
        int rootVal = preOrder[preIndex[0]];
        preIndex[0]++;

        Node root = new Node(rootVal);

        // Index of root in inorder to create the left and right subtree
        int index = inOrderIndex.get(rootVal);

        // Recursively create the left and right subtree
        root.left = buildTreeRecur(inOrder, preOrder, preIndex, left, index - 1, inOrderIndex);
        root.right = buildTreeRecur(inOrder, preOrder, preIndex, index + 1, right, inOrderIndex);

        return root;
    }

    public static void postOrderTraversal(Node node, List<Node> postOrder) {
        if (node == null) {
            return;
        }

        // Traverse left subtree
        postOrderTraversal(node.left, postOrder);

        // Traverse right subtree
        postOrderTraversal(node.right, postOrder);

        postOrder.add(node);
    }

    public static int[] inputGraph(int nVertices) throws IOException {
        int[] order = new int[nVertices];
        for (int i = 0; i < order.length; i++) {
            order[i] = SCANNER.nextInt();
        }
        return order;
    }

    static class Node {
        int val;
        Node left, right;

        public Node(int id) {
            this.val = id;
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
