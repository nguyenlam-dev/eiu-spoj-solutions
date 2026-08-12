import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class EIFOLTRE {
    static final Scanner SCANNER = new Scanner(System.in);
    static final StringBuilder STRINGBUILDER = new StringBuilder();

    public static void main(String[] args) {
        int nVertices = SCANNER.nextInt();
        Map<String, Vertex> graph = new HashMap<>();

        connectGraph(nVertices - 1, graph);

        String nameOfPeak = SCANNER.next();
        Vertex peak = graph.get(nameOfPeak);

        DFS(peak, 0);

        System.out.println(STRINGBUILDER.toString());
    }

    public static void connectGraph(int nEdges, Map<String, Vertex> graph) {
        for (int i = 0; i < nEdges; i++) {
            String name1 = SCANNER.next();
            String name2 = SCANNER.next();

            addIfNotExists(name1, graph);
            addIfNotExists(name2, graph);

            connectTwoVertices(name1, name2, graph);
        }
    }

    public static void connectTwoVertices(String name1, String name2, Map<String, Vertex> graph) {
        Vertex v1 = graph.get(name1);
        Vertex v2 = graph.get(name2);

        v1.connect(v2);
        v2.connect(v1);
    }

    public static void addIfNotExists(String name, Map<String, Vertex> graph) {
        if (!graph.containsKey(name)) {
            graph.put(name, new Vertex(name));
        }
    }

    public static void DFS(Vertex current, int level) {
        current.visited = true;
        current.sortNeighbours();
        appendBranch(level, current.name);
        for (Vertex next : current.neighbours) {
            if (!next.visited) {
                DFS(next, level + 1);
            }
        }
    }

    public static void appendBranch(int level, String name) {
        STRINGBUILDER.append("-");
        for (int i = 0; i < level; i++) {
            STRINGBUILDER.append("---");
        }
        STRINGBUILDER.append(name).append("\n");
    }

    static class Vertex {
        String name;
        boolean visited;
        List<Vertex> neighbours = new ArrayList<>();

        public Vertex(String name) {
            this.name = name;
        }

        public void connect(Vertex vertex) {
            neighbours.add(vertex);
        }

        public void sortNeighbours() {
            neighbours.sort((n1, n2) -> n1.name.compareToIgnoreCase(n2.name));
        }
    }
}
