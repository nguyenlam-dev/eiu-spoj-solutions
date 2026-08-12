import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Scanner;

public class EIPEOYMK {
    static final Scanner SCANNER = new Scanner(System.in);
    static final StringBuilder STRINGBUILDER = new StringBuilder();

    public static void main(String[] args) {
        int nVertices = SCANNER.nextInt();
        int nEdges = SCANNER.nextInt();

        Vertex[] graph = createGraph(nVertices);
        connectGraph(nEdges, graph);

        int rootId = SCANNER.nextInt();
        Vertex root = graph[rootId];
        BFS(root);

        int nQueries = SCANNER.nextInt();
        doQueries(nQueries);

        System.out.print(STRINGBUILDER);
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

            u.connect(v);
            v.connect(u);
        }
    }

    public static void doQueries(int nQueries) {
        for (int i = 0; i < nQueries; i++) {
            appendByQuery(SCANNER.nextInt());
        }
    }

    static Map<Integer, List<Vertex>> levelToFriends = new HashMap<>();

    public static void BFS(Vertex root) {
        Queue<Vertex> vQueue = new ArrayDeque<>();
        root.visited = true;
        root.level = 0;
        vQueue.add(root);

        while (!vQueue.isEmpty()) {
            Vertex current = vQueue.poll();
            addFriendIntoMap(current.level, current);

            for (Vertex next : current.neighbours) {
                if (!next.visited) {
                    next.visited = true;
                    next.level = current.level + 1;
                    vQueue.add(next);
                }
            }
        }
    }

    public static void addFriendIntoMap(int level, Vertex friend) {
        List<Vertex> friends = levelToFriends.getOrDefault(level, new ArrayList<>());
        friends.add(friend);
        levelToFriends.put(level, friends);
    }

    public static void appendByQuery(int level) {
        List<Vertex> friends = levelToFriends.get(level);

        if (friends == null || friends.isEmpty()) {
            STRINGBUILDER.append(-1);
        } else {
            sortFriends(friends);
            for (Vertex friend : friends) {
                STRINGBUILDER.append(friend.id).append(" ");
            }
        }

        STRINGBUILDER.append("\n");
    }

    public static void sortFriends(List<Vertex> friends) {
        friends.sort(Comparator.comparingInt((Vertex v) -> v.id));
    }

    static class Vertex {
        int id;
        boolean visited;
        int level;
        List<Vertex> neighbours = new ArrayList<>();

        public Vertex(int id) {
            this.id = id;
        }

        public void connect(Vertex vertex) {
            neighbours.add(vertex);
        }

    }
}
