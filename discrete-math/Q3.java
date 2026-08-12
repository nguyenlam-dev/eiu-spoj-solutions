import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Q3 {
    static Scanner reader = new Scanner(System.in);
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) {
        int nVertices = reader.nextInt();
        int nEdges = reader.nextInt();

        Vertex[] vertices = readGraph(nVertices);
        connectEdges(vertices, nEdges);

        // Discon and Con Graph.
        DFS(vertices[0]);



        System.out.println(sb);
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

    static int count = 0;

    static void DFS(Vertex current) {
        current.visited = true;
        count++;
        for (Vertex next : current.adjacentV) {
            if (!next.visited) {
                next.parent = current;
                next.lengthFromRoot = current.lengthFromRoot + 1;
                DFS(next);
            }
        }
    }

    static void reset(Vertex[] vertices) {
        for (Vertex vertex : vertices) {
            vertex.visited = false;
            vertex.parent = null;
            vertex.lengthFromRoot = 0;
        }
    }


    static class Vertex {
        int id;
        boolean visited;
        Vertex parent;
        int lengthFromRoot = 0;
        List<Vertex> adjacentV = new ArrayList<>();

        public Vertex(int id) {
            this.id = id;
        }

        void connect(Vertex v) {
            adjacentV.add(v);
        }
    }
}
