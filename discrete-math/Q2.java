import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Q2 {
    static Scanner reader = new Scanner(System.in);
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) {
        int nVertices = reader.nextInt();
        int rootId = reader.nextInt();

        Vertex[] vertices = readGraph(nVertices);
        connectEdges(vertices, nVertices - 1);

        countLeaves(vertices);
        plantTrees(vertices);

        DFS(vertices[rootId]);

        append(vertices);
        print();
    }

    static Vertex[] readGraph(int nVertices) {
        Vertex[] vertices = new Vertex[nVertices];
        for (int i = 0; i < vertices.length; i++) {
            vertices[i] = new Vertex(i);
        }
        return vertices;
    }

    static void connectEdges(Vertex[] vertices, int nEdges) {
        for (int i = 0; i < nEdges; i++) {
            Vertex u = vertices[reader.nextInt()];
            Vertex v = vertices[reader.nextInt()];
            u.connect(v);
        }
    }

    static int count = 0;

    static void countLeaves(Vertex[] vertices) {
        for (Vertex vertex : vertices) {
            if (!vertex.parent) {
                count++;
            }
        }
    }

    static void plantTrees(Vertex[] vertices) {
        for (int i = 0; i < count; i++) {
            vertices[reader.nextInt()].nTrees = reader.nextInt();
        }
    }

    static void DFS(Vertex current) {
        current.visited = true;
        for (Vertex child : current.adjacentV) {
            if (!child.visited) {
                DFS(child);
                current.nTrees += child.nTrees;
            }
        }
    }

    static void append(Vertex[] vertices) {
        for (Vertex v : vertices) {
            sb.append(v.id).append(" ").append(v.nTrees).append("\n");
        }
    }

    static void print(){
        System.out.println(sb);
    }

    static class Vertex {
        int id;
        boolean visited;
        boolean parent = false;
        int nTrees;
        List<Vertex> adjacentV = new ArrayList<>();

        public Vertex(int id) {
            this.id = id;
        }

        void connect(Vertex v) {
            adjacentV.add(v);
            this.parent = true;
        }

        boolean hasChildren() {
            return adjacentV.size() > 0;
        }
    }
}
