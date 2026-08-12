import java.util.*;
import java.io.*;

public class EIUSEFI2 {
    static final FastScanner SCANNER = new FastScanner();
    static final StringBuilder STRINGBUILDER = new StringBuilder();

    public static void main(String[] args) throws Exception {
        int nNodes = SCANNER.nextInt();
        int nEdges = nNodes - 1;

        Map<String, Node> map = connectGraph(nEdges);

        Node root = map.get(SCANNER.next());
        String keyword = SCANNER.next();
        DFS(root, keyword);

        System.out.print(STRINGBUILDER.toString());
    }

    public static int DFS(Node current, String keyword) {
        current.visited = true;
        current.sortNeighboursByName();

        boolean noChild = true;

        for (Node next : current.neighbours) {
            if (!next.visited) {
                noChild = false;
                current.nMatches += DFS(next, keyword);
            }
        }

        if (noChild && current.hasKeyword(keyword)) {
            current.nMatches++;
        }

        if (!noChild && current.nMatches > 0) {
            appendNode(current.name, current.nMatches);
        }

        return current.nMatches;
    }

    public static Map<String, Node> connectGraph(int nEdges) throws IOException {
        Map<String, Node> map = new HashMap<>();
        for (int i = 0; i < nEdges; i++) {
            String nameU = SCANNER.next();
            String nameV = SCANNER.next();

            Node u = map.computeIfAbsent(nameU, Node::new);
            Node v = map.computeIfAbsent(nameV, Node::new);

            u.connect(v);
            v.connect(u);
        }
        return map;
    }

    public static void appendNode(String name, int nMatches) {
        STRINGBUILDER.append(name).append(" ").append(nMatches).append("\n");
    }

    static class Node {
        String name;
        boolean visited = false;

        int nMatches = 0;
        List<Node> neighbours = new ArrayList<>();

        public Node(String name) {
            this.name = name;
        }

        public void connect(Node node) {
            neighbours.add(node);
        }

        public void sortNeighboursByName() {
            neighbours.sort((v1, v2) -> v1.name.compareToIgnoreCase(v2.name));
        }

        public boolean hasKeyword(String keyword) {
            return name.toLowerCase().contains(keyword.toLowerCase());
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
