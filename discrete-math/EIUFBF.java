import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class EIUFBF {
    static final Scanner SCANNER = new Scanner(System.in);
    static final StringBuilder STRINGBUILDER = new StringBuilder();

    public static void main(String[] args) {
        int nVertices = SCANNER.nextInt();
        int nEdges = SCANNER.nextInt();

        Vertex[] graph = createGraph(nVertices);
        connectGraph(nEdges, graph);

        traverseEachCC(graph);
        System.out.print(STRINGBUILDER.toString());
    }

    public static Vertex[] createGraph(int nVertices) {
        Vertex[] graph = new Vertex[nVertices];

        for (int i = 0; i < graph.length; i++) {
            graph[i] = new Vertex(i + 1, SCANNER.next());
        }

        return graph;
    }

    public static void connectGraph(int nEdges, Vertex[] graph) {
        for (int i = 0; i < nEdges; i++) {
            Vertex u = graph[SCANNER.nextInt() - 1];
            Vertex v = graph[SCANNER.nextInt() - 1];

            u.connect(v);
            v.connect(u);
        }
    }

    static ConnectedComponent connectedComponent;

    public static void traverseEachCC(Vertex[] graph) {
        List<ConnectedComponent> allComponents = new ArrayList<>();
        for (Vertex vertex : graph) {
            if (!vertex.visited) {
                connectedComponent = new ConnectedComponent();
                DFS(vertex);
                allComponents.add(connectedComponent);
            }
        }
        allComponents.sort(Comparator.comparingInt(cc -> cc.maxId));
        appendCCs(allComponents);
    }

    private static void appendCCs(List<ConnectedComponent> allComponents) {
        for (ConnectedComponent cc : allComponents) {
            STRINGBUILDER.append(cc.maxId).append(" ")
                    .append(cc.nMales).append(" ").append(cc.nFemales).append("\n");
        }
    }

    public static void DFS(Vertex current) {
        current.visited = true;

        if (current.isMale()) {
            connectedComponent.nMales++;
        } else {
            connectedComponent.nFemales++;
        }

        if (connectedComponent.maxId < current.id) {
            connectedComponent.maxId = current.id;
        }

        for (Vertex next : current.neighbours) {
            if (!next.visited) {
                DFS(next);
            }
        }
    }

    static class ConnectedComponent {
        int nMales = 0;
        int nFemales = 0;
        int maxId = -1;
    }

    static class Vertex {
        int id;
        boolean visited;
        String gender;
        List<Vertex> neighbours = new ArrayList<>();

        public Vertex(int id, String gender) {
            this.id = id;
            this.gender = gender;
        }

        public void connect(Vertex vertex) {
            neighbours.add(vertex);
        }

        public boolean isMale() {
            return gender.equalsIgnoreCase("Nam");
        }
    }
}
