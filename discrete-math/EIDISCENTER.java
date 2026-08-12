import java.io.*;
import java.util.*;

public class EIDISCENTER {
    static InputReader reader = new InputReader(System.in);

    static class Vertex {
        int id;
        List<Edge> adj = new ArrayList<>();

        int subSize;          // số node trong subtree
        long subDist;         // tổng khoảng cách tới subtree
        long totalDist;       // tổng khoảng cách tới toàn cây

        Vertex(int id) {
            this.id = id;
        }
    }

    static class Edge {
        Vertex to;
        int cost;

        Edge(Vertex to, int cost) {
            this.to = to;
            this.cost = cost;
        }
    }

    public static void main(String[] args) throws Exception {
        int n = reader.nextInt();
        Vertex[] vertices = new Vertex[n];
        for (int i = 0; i < n; i++) vertices[i] = new Vertex(i);

        for (int i = 0; i < n - 1; i++) {
            Vertex u = vertices[reader.nextInt()];
            Vertex v = vertices[reader.nextInt()];
            int w = reader.nextInt();
            u.adj.add(new Edge(v, w));
            v.adj.add(new Edge(u, w));
        }

        // DFS 1: tính subSize và subDist
        dfs1(vertices[0], null);

        // DFS 2: reroot để tính totalDist cho mọi node
        vertices[0].totalDist = vertices[0].subDist;
        dfs2(vertices[0], null, n);

        // tìm kết quả nhỏ nhất
        long ans = Long.MAX_VALUE;
        for (Vertex v : vertices) {
            ans = Math.min(ans, v.totalDist);
        }

        System.out.println(ans);
    }

    // DFS 1: subtree DP
    static void dfs1(Vertex u, Vertex parent) {
        u.subSize = 1;
        u.subDist = 0;

        for (Edge e : u.adj) {
            Vertex v = e.to;
            if (v == parent) continue;

            dfs1(v, u);

            u.subSize += v.subSize;
            u.subDist += v.subDist + (long) v.subSize * e.cost;
        }
    }

    // DFS 2: reroot DP
    static void dfs2(Vertex u, Vertex parent, int n) {
        for (Edge e : u.adj) {
            Vertex v = e.to;
            if (v == parent) continue;

            v.totalDist = u.totalDist
                    - (long) v.subSize * e.cost
                    + (long) (n - v.subSize) * e.cost;

            dfs2(v, u, n);
        }
    }

    /* ================= INPUT READER ================= */

    static class InputReader {
        BufferedReader reader;
        StringTokenizer tokenizer;

        InputReader(InputStream in) {
            reader = new BufferedReader(new InputStreamReader(in));
        }

        String next() throws IOException {
            while (tokenizer == null || !tokenizer.hasMoreTokens()) {
                tokenizer = new StringTokenizer(reader.readLine());
            }
            return tokenizer.nextToken();
        }

        int nextInt() throws IOException {
            return Integer.parseInt(next());
        }
    }
}
