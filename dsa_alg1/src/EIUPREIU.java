import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class EIUPREIU {
    static InputReader reader = new InputReader(System.in);
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) {
        int height = reader.nextInt();
        drawEIU(height);
        System.out.print(sb);
    }

    static void drawEIU(int height) {
        int half = height / 2;
        drawTopHalf(half);
        drawBottomHalf(half);
    }

    static void drawTopHalf(int half) {
        appendSpaces(1);
        appendDashes(half);
        appendSpaces(5 + half);
        newLine();

        for (int i = 1; i < half; i++) {
            drawVerticalSection(half);
        }

        drawTopEnd(half);
    }

    static void drawBottomHalf(int half) {
        for (int i = 1; i < half; i++) {
            drawVerticalSection(half);
        }

        drawBottomEnd(half);
    }

    static void drawVerticalSection(int half) {
        sb.append("|");
        appendSpaces(half + 1);
        sb.append("| ");
        sb.append("|");
        appendSpaces(half);
        sb.append("|\n");
    }

    static void drawTopEnd(int half) {
        sb.append("|");
        appendDashes(half);
        sb.append(" | |");
        appendSpaces(half);
        sb.append("|\n");
    }

    static void drawBottomEnd(int half) {
        sb.append("|");
        appendDashes(half);
        sb.append(" | |");
        appendDashes(half);
        sb.append("|\n");
    }

    static void appendDashes(int count) {
        sb.append("_".repeat(Math.max(0, count)));
    }

    static void appendSpaces(int count) {
        sb.append(" ".repeat(Math.max(0, count)));
    }

    static void newLine() {
        sb.append("\n");
    }

    // Utility class for fast input
    static class InputReader {
        BufferedReader reader;
        StringTokenizer tokenizer;
        String temp;

        public InputReader(InputStream stream) {
            reader = new BufferedReader(new InputStreamReader(stream));
        }

        public String next() {
            while (tokenizer == null || !tokenizer.hasMoreTokens()) {
                try {
                    if (temp != null) {
                        tokenizer = new StringTokenizer(temp);
                        temp = null;
                    } else {
                        tokenizer = new StringTokenizer(reader.readLine());
                    }
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
            return tokenizer.nextToken();
        }

        public int nextInt() {
            return Integer.parseInt(next());
        }
    }
}
