import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class EIMAXGRP {
    static final Scanner SCANNER = new Scanner(System.in);
    static final StringBuilder STRINGBUILDER = new StringBuilder();

    public static void main(String[] args) {
        int nVertices = SCANNER.nextInt();
        int nEdges = SCANNER.nextInt();

        Vertex[] graph = createGraph(nVertices);
        connectGraph(nEdges, graph);

        traverseGraph(graph);

        appendBestComponent();
        printResult();
    }

    public static Vertex[] createGraph(int nVertices) {
        Vertex[] graph = new Vertex[nVertices];

        for (int i = 0; i < graph.length; i++) {
            graph[i] = new Vertex(i, SCANNER.nextInt());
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

    public static void appendBestComponent() {
        if (bestComponent == null) {
            return;
        }

        for (Vertex vertex : bestComponent) {
            STRINGBUILDER.append(vertex.id).append(" ");
        }
    }

    public static void printResult() {
        System.out.print(STRINGBUILDER.toString());
    }

    public static void traverseGraph(Vertex[] graph) {
        for (Vertex vertex : graph) {
            if (!vertex.visited) {
                List<Vertex> currentComponent = new ArrayList<>();
                Map<Integer, Integer> frequencyMap = new HashMap<>();

                // CORE IDEA: BROWSE → ASSIGN IF (LOCAL FREQUENCY > GLOBAL FREQUENCY) THEN GET
                // BEST COMPONENT.
                // APPLY FOR EACH COMPONENT
                DFS(vertex, currentComponent, frequencyMap);
                updateGlobalMaxFrequency(currentComponent, frequencyMap);
            }
        }
    }

    public static void DFS(Vertex current, List<Vertex> currentComponent, Map<Integer, Integer> frequencyMap) {
        current.visited = true;

        currentComponent.add(current);
        updateFrequency(current.value, frequencyMap);

        for (Vertex next : current.neighbours) {
            if (!next.visited) {
                DFS(next, currentComponent, frequencyMap);
            }
        }
    }

    public static void updateFrequency(int value, Map<Integer, Integer> valueFrequencyMap) {
        int frequency = valueFrequencyMap.getOrDefault(value, 0) + 1;
        valueFrequencyMap.put(value, frequency);
    }

    public static void updateGlobalMaxFrequency(List<Vertex> currentComponent, Map<Integer, Integer> frequencyMap) {
        int largestFrequency = findLargestFrequency(frequencyMap);

        if (globalMaxFrequency < largestFrequency) {
            globalMaxFrequency = largestFrequency;
            bestComponent = currentComponent;
        }
    }

    public static int findLargestFrequency(Map<Integer, Integer> frequencyMap) {
        int largest = Integer.MIN_VALUE;
        for (int value : frequencyMap.values()) {
            if (largest < value) {
                largest = value;
            }
        }
        return largest;
    }

    static int globalMaxFrequency = -1;
    static List<Vertex> bestComponent = null;

    static class Vertex {
        int id;
        int value;
        boolean visited;
        List<Vertex> neighbours = new ArrayList<>();

        public Vertex(int id, int value) {
            this.id = id;
            this.value = value;
        }

        public void connect(Vertex vertex) {
            neighbours.add(vertex);
        }

        public void sortNeighbours() {
            neighbours.sort((v1, v2) -> Integer.compare(v1.id, v2.id));
        }
    }
}
