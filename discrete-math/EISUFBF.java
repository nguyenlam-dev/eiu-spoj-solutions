import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class EISUFBF {
    static final Scanner SCANNER = new Scanner(System.in);

    public static void main(String[] args) {
        int nVertices = SCANNER.nextInt();
        int nEdges = SCANNER.nextInt();
        int minFriends = SCANNER.nextInt();

        Vertex[] graph = createGraph(nVertices);
        connectGraph(nEdges, graph);

        printLessFriendNeighbours(graph, minFriends);
    }

    public static Vertex[] createGraph(int nVertices) {
        Vertex[] graph = new Vertex[nVertices];

        for (int i = 0; i < graph.length; i++) {
            graph[i] = new Vertex(i);
        }

        return graph;
    }

    public static void connectGraph(int nEdges, Vertex[] graph) {
        for (int i = 0; i < nEdges; i++) {
            Vertex u = graph[SCANNER.nextInt()];
            Vertex v = graph[SCANNER.nextInt()];

            v.connect(u);
            u.connect(v);
        }
    }

    public static void printLessFriendNeighbours(Vertex[] graph, int minFriends) {
        for (Vertex vertex : graph) {
            List<Vertex> filteredNeighbours = vertex.getNeighboursWithDegreeLessThan(minFriends);
            printNeighbours(vertex, filteredNeighbours);
        }
    }

    public static void printNeighbours(Vertex current, List<Vertex> lessFriendNeighbour) {
        System.out.print(current.id + " ");
        for (Vertex vertex : lessFriendNeighbour) {
            System.out.print(vertex.id + " ");
        }
        System.out.println();
    }

    static class Vertex {
        int id;
        List<Vertex> neighbours = new ArrayList<>();

        public Vertex(int id) {
            this.id = id;
        }

        public void connect(Vertex vertex) {
            neighbours.add(vertex);
        }

        public int getDegree() {
            return neighbours.size();
        }

        public boolean hasNeighbour(Vertex v) {
            return neighbours.contains(v);
        }

        public void sortNeighboursById() {
            neighbours.sort((n1, n2) -> Integer.compare(n1.id, n2.id));
        }

        public List<Vertex> getNeighboursWithDegreeLessThan(int minFriends) {
            List<Vertex> filteredNeighbours = new ArrayList<>();
            for (Vertex neighbour : neighbours) {
                if (neighbour.getDegree() < minFriends) {
                    filteredNeighbours.add(neighbour);
                }
            }

            filteredNeighbours.sort((v1, v2) -> Integer.compare(v1.id, v2.id));
            return filteredNeighbours;
        }
    }
}
