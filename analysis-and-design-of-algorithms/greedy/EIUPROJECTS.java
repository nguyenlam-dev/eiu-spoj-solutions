import java.util.Arrays;
import java.util.PriorityQueue;
import java.util.Scanner;

public class EIUPROJECTS {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int numberOfProjects = scanner.nextInt();

        long[][] projects = new long[numberOfProjects][2];
        for (int i = 0; i < projects.length; i++) {
            projects[i][0] = scanner.nextLong();
            projects[i][1] = scanner.nextLong();
        }

        scanner.close();

        // Sort by deadline first, then time.
        Arrays.sort(projects, (a, b) -> {
            int compare = Long.compare(a[1], b[1]);
            if (compare != 0)
                return compare;
            return Long.compare(a[0], b[0]);
        });

        PriorityQueue<Long> maxHeap = new PriorityQueue<>((a, b) -> Long.compare(b, a));
        long totalTime = 0;

        for (int i = 0; i < numberOfProjects; i++) {
            long time = projects[i][0];
            long deadline = projects[i][1];

            totalTime += time;
            maxHeap.add(time);

            // If totalTime > deadline, then t_i is not suitable for completion by the deadline.
            if (totalTime > deadline) {
                long longest = maxHeap.poll();
                totalTime -= longest;
            }
        }

        System.out.print(maxHeap.size());
    }
}
