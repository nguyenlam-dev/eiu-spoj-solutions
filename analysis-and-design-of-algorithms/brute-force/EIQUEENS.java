import java.util.Scanner;

public class EIQUEENS {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean[] rows = new boolean[8];
        boolean[] cols = new boolean[8];
        // Index of Left Diagonal: row - col + 7
        boolean[] leftDiagonal = new boolean[15];

        // Index of Right Diagonal: row + col
        boolean[] rightDiagonal = new boolean[15];

        int queenCount = 0;

        for (int row = 0; row < rows.length; row++) {
            String line = scanner.next();

            for (int col = 0; col < cols.length; col++) {
                if (line.charAt(col) == '*') {
                    if (rows[row] || cols[col] || leftDiagonal[row - col + 7] || rightDiagonal[row + col]) {
                        System.out.print("invalid");
                        return;
                    }

                    rows[row] = true;
                    cols[col] = true;
                    leftDiagonal[row - col + 7] = true;
                    rightDiagonal[row + col] = true;
                    queenCount++;
                }
            }
        }

        if (queenCount == 8) {
            System.out.print("valid");
        } else {
            System.out.print("invalid");
        }
    }
}
