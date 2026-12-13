import java.util.Scanner;

public class EI2223Q1ADAF3 {
    static final long NEG = Long.MIN_VALUE / 2; // "impossible" state, safe from overflow

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int numberOfTrees = scanner.nextInt();

        // Each tree i has 3 possible states; each array stores the best total for that
        // state.
        long[] notCut = new long[numberOfTrees + 1]; // tree i is not cut
        long[] cutStart = new long[numberOfTrees + 1]; // tree i starts a new chain (length 1, not valid yet)
        long[] cutValid = new long[numberOfTrees + 1]; // tree i is in a chain of length >= 2

        // Virtual tree 0: nothing has been cut yet, so only "not cut" is possible.
        notCut[0] = 0;
        cutStart[0] = NEG;
        cutValid[0] = NEG;

        for (int i = 1; i <= numberOfTrees; i++) {
            long value = scanner.nextInt();

            /*
             * Not cutting tree i is allowed only if the previous tree does not leave
             * an unfinished chain. So the previous tree must either:
             * 1. not be cut, or
             * 2. end a valid chain (length >= 2).
             * Take the better of the two.
             */
            notCut[i] = Math.max(notCut[i - 1], cutValid[i - 1]);

            /*
             * Starting a new chain at tree i requires the previous tree to be not cut.
             */
            cutStart[i] = notCut[i - 1] + value;

            /*
             * Tree i joins the chain that the previous tree belongs to. That chain
             * either just started at the previous tree, or is already valid.
             * Take the better one and add the value of tree i.
             */
            cutValid[i] = Math.max(cutStart[i - 1], cutValid[i - 1]) + value;
        }

        scanner.close();

        /*
         * The last tree must not leave an unfinished chain, so the answer is the better
         * of:
         * - the last tree is not cut, or
         * - the last tree ends a valid chain.
         */
        System.out.print(Math.max(notCut[numberOfTrees], cutValid[numberOfTrees]));
    }
}
