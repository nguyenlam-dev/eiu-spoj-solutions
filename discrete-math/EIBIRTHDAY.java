import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class EIBIRTHDAY {
    static final Scanner SCANNER = new Scanner(System.in);

    public static void main(String[] args) {
        int nVertices = SCANNER.nextInt();
        int nEdges = SCANNER.nextInt();
        int currentDate = SCANNER.nextInt();
        int nextKDays = SCANNER.nextInt();

        Vertex[] graph = createGraph(nVertices);
        connectGraph(nEdges, graph);

        printNeighbours(currentDate, nextKDays, graph);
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


    public static void printNeighbours(int currentDate, int nextKDays, Vertex[] graph) {
        for (Vertex vertex : graph) {
            vertex.countNextKDaysFriends(currentDate, nextKDays);
            System.out.print(vertex.getNextKDaysCounter() + " ");
        }
    }

    static class Vertex {
        int id;
        int dateOfBirth;
        int nextKDaysCounter = 0;

        List<Vertex> neighbours = new ArrayList<>();

        public Vertex(int id, int dateOfBirth) {
            this.id = id;
            this.dateOfBirth = dateOfBirth;
        }

        public void connect(Vertex vertex) {
            neighbours.add(vertex);
        }

        public void countNextKDaysFriends(int currentDate, int nextKDays) {
            for (Vertex neighbour : neighbours) {
                if (hasBirthdayWithinDays(currentDate, nextKDays, neighbour.dateOfBirth)) {
                    nextKDaysCounter++;
                }
            }
        }

        private boolean hasBirthdayWithinDays(int current, int k, int dob) {
            if (hasPassedNewYear(current, k)) {
                // oldK = 365 - current;
                int newK = k - (365 - current);
                return (hasBirthdayInPrevYear(current, dob) || hasBirthdayInNextYear(newK, dob));
            } else {
                return hasBirthdayInCurrYear(current, dob, k);
            }
        }

        // CASE: (CURRENT + K) STILL IN OLD YEAR
        private boolean hasBirthdayInCurrYear(int current, int dob, int k) {
            return current <= dob && dob <= current + k;
        }
        // END CASE

        // CASE: (CURRENT + K) IN NEW YEAR.
        private boolean hasBirthdayInPrevYear(int current, int dob) {
            return current <= dob;
        }

        private boolean hasBirthdayInNextYear(int newK, int dob) {
            return dob <= newK;
        }
        // END CASE

        private boolean hasPassedNewYear(int current, int k) {
            return current + k > 365;
        }

        public int getNextKDaysCounter() {
            return nextKDaysCounter;
        }

    }
}
