
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.Scanner;

public class Q1 {
    static Scanner reader = new Scanner(System.in);
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) {
        int nVertices = reader.nextInt();
        int nEdges = reader.nextInt();
        int nQueries = reader.nextInt();

        Vertex[] vertices = readGraph(nVertices);
        connectEdges(vertices, nEdges);

        append(vertices, nQueries);
        print();
    }

    static Vertex[] readGraph(int nVertices) {
        Vertex[] vertices = new Vertex[nVertices];
        for (int i = 0; i < vertices.length; i++) {
            vertices[i] = new Vertex(i + 1);
        }
        return vertices;
    }

    static void connectEdges(Vertex[] vertices, int nEdges) {
        for (int i = 0; i < nEdges; i++) {
            Vertex u = vertices[reader.nextInt() - 1];
            Vertex v = vertices[reader.nextInt() - 1];

            u.connect(v);
            v.connect(u);
        }
    }

    static void BFS(Vertex root, int level) {
        Queue<Vertex> queue = new ArrayDeque<>();
        root.level = level;
        root.visited = true;
        queue.add(root);
        while (!queue.isEmpty()) {
            Vertex current = queue.poll();
            for (Vertex child : current.adjacentV) {
                if (!child.visited) {
                    child.visited = true;
                    child.level = current.level + 1;
                    queue.add(child);
                }
            }
        }
    }

    static void reset(Vertex[] vertices) {
        for (Vertex vertex : vertices) {
            vertex.visited = false;
            vertex.level = -1;
        }
    }

    static void append(Vertex[] vertices, int nQueries) {
        for (int i = 0; i < nQueries; i++) {
            int uId = reader.nextInt();
            int vId = reader.nextInt();
            Vertex u = vertices[uId - 1];
            Vertex v = vertices[vId - 1];

            reset(vertices);
            BFS(u, 0);

            sb.append(v.level).append("\n");
        }
    }

    static void print() {
        System.out.println(sb);
    }

    static class Vertex {
        int id;
        boolean visited;
        int level = -1;
        List<Vertex> adjacentV = new ArrayList<>();

        public Vertex(int id) {
            this.id = id;
        }

        void connect(Vertex v) {
            adjacentV.add(v);
        }
    }

}
