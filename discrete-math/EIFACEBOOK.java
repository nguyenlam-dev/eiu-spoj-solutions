import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class EIFACEBOOK {
    static Scanner reader = new Scanner(System.in);

    public static void main(String[] args) {
        int nVertices = reader.nextInt();
        int nEdges = reader.nextInt();

        Vertex[] graph = createGraph(nVertices);
        connectGraph(nEdges, graph);

        printOppositeGenders(graph);
    }

    public static Vertex[] createGraph(int nVertices) {
        Vertex[] graph = new Vertex[nVertices + 1];

        for (int i = 1; i < graph.length; i++) {
            String gender = reader.next();
            graph[i] = new Vertex(i, gender);
        }

        return graph;
    }

    public static void connectGraph(int nEdges, Vertex[] graph) {
        for (int i = 0; i < nEdges; i++) {
            Vertex u = graph[reader.nextInt()];
            Vertex v = graph[reader.nextInt()];

            if (!u.hasNeighbour(v)) {
                u.connect(v);
                v.connect(u);
            }
        }
    }

    public static void printOppositeGenders(Vertex[] graph) {
        for (int i = 1; i < graph.length; i++) {
            Vertex vertex = graph[i];
            System.out.print(vertex.getOppositeGenderCounter() + " ");
        }
    }

    static class Vertex {
        int id;
        int oppositeGenderCounter;
        String gender;

        List<Vertex> neighbours = new ArrayList<>();

        public Vertex(int id, String gender) {
            this.id = id;
            this.gender = gender;
            oppositeGenderCounter = 0;
        }

        public int getOppositeGenderCounter() {
            return oppositeGenderCounter;
        }

        public boolean hasNeighbour(Vertex neighbour) {
            return neighbours.contains(neighbour);
        }

        public void connect(Vertex neighbour) {
            neighbours.add(neighbour);
            if (!isSameGender(neighbour)) {
                oppositeGenderCounter++;
            }
        }

        private boolean isSameGender(Vertex neighbour) {
            return gender.equals(neighbour.gender);
        }

    }
}
