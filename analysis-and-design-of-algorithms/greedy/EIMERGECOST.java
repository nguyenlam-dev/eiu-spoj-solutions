import java.util.PriorityQueue;
import java.util.Scanner;

public class EIMERGECOST {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int numberOfFiles = scanner.nextInt();

        PriorityQueue<Long> minCostHeap = new PriorityQueue<>((s1, s2) -> Long.compare(s1, s2));
        for (int i = 0; i < numberOfFiles; i++) {
            long fileSize = scanner.nextInt();
            minCostHeap.add(fileSize);
        }

        scanner.close();

        long minTotalCost = 0;
        while (minCostHeap.size() > 1) {
            long size1 = minCostHeap.poll();
            long size2 = minCostHeap.poll();

            long sum = size1 + size2;
            minTotalCost += sum;

            minCostHeap.add(sum);
        }

        System.out.print(minTotalCost);
    }
}
