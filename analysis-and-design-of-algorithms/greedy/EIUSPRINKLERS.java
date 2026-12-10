import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class EIUSPRINKLERS {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int numberOfSprinklers = scanner.nextInt();
        int length = scanner.nextInt();

        List<Segment> segments = readInput(numberOfSprinklers, scanner);

        segments.sort((s1, s2) -> Integer.compare(s1.left, s2.left));

        int target = 0;
        int nextTarget = 0;
        int ans = 0;
        int i = 0;

        while (target < length) {
            nextTarget = target;

            while (i < numberOfSprinklers && segments.get(i).left <= target) {
                nextTarget = Math.max(nextTarget, segments.get(i).right);
                i++;
            }

            if (nextTarget == target) {
                System.out.print(-1);
                return;
            }

            target = nextTarget;
            ans = ans + 1;
        }

        System.out.print(ans);
    }

    static List<Segment> readInput(int numberOfSprinklers, Scanner scanner) {
        List<Segment> segments = new ArrayList<>();
        for (int i = 0; i < numberOfSprinklers; i++) {
            int position = scanner.nextInt();
            int radius = scanner.nextInt();
            segments.add(new Segment(position - radius, position + radius));
        }
        return segments;
    }

    static class Segment {
        int left, right;

        public Segment(int left, int right) {
            this.left = left;
            this.right = right;
        }

    }
}
