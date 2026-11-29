import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class EIUGAME3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int r = ni();
        int c = ni();

        long[][] dp = new long[r + 1][c + 1];
        int[][] count = new int[r + 1][c + 1];

        for (int i = 1; i <= r; i++) {
            dp[i][0] = Long.MIN_VALUE;
        }

        for (int i = 1; i <= c; i++) {
            dp[0][i] = Long.MIN_VALUE;
        }

        dp[0][1] = 0;
        count[0][1] = 1;

        for (int i = 1; i <= r; i++) {
            for (int j = 1; j <= c; j++) {
                long number = nl();

                dp[i][j] = number + Math.max(dp[i - 1][j], dp[i][j - 1]);

                if (dp[i - 1][j] < dp[i][j - 1]) {
                    count[i][j] += count[i][j - 1];
                } else if (dp[i - 1][j] > dp[i][j - 1]) {
                    count[i][j] += count[i - 1][j];
                } else {
                    count[i][j] += (count[i - 1][j] + count[i][j - 1]) % 10_000_000L;
                }
            }
        }

        sc.close();

        List<Character> path = new ArrayList<>();
        int i = r;
        int j = c;

        while (!(i == 1 && j == 1)) {
            if (dp[i - 1][j] < dp[i][j - 1]) {
                path.add('R');
                j--;
            } else {
                path.add('D');
                i--;
            }
        }


        System.out.println(dp[r][c]);
        System.out.println(count[r][c]);

        StringBuilder sb = new StringBuilder();
        for (int index = path.size() - 1; index >= 0; index--) {
            sb.append(path.get(index)).append(" ");
        }

        System.out.print(sb);
    }

    static InputStream is = System.in;
    static byte[] inbuf = new byte[1 << 24];
    static int lenbuf = 0, ptrbuf = 0;

    static int readByte() {
        if (lenbuf == -1)
            throw new InputMismatchException();
        if (ptrbuf >= lenbuf) {
            ptrbuf = 0;
            try {
                lenbuf = is.read(inbuf);
            } catch (IOException e) {
                throw new InputMismatchException();
            }
            if (lenbuf <= 0)
                return -1;
        }
        return inbuf[ptrbuf++];
    }

    static boolean isSpaceChar(int c) {
        return !(c >= 33 && c <= 126);
    }

    static int skip() {
        int b;
        while ((b = readByte()) != -1 && isSpaceChar(b))
            ;
        return b;
    }

    static double nd() {
        return Double.parseDouble(ns());
    }

    static char nc() {
        return (char) skip();
    }

    static String ns() {
        int b = skip();
        StringBuilder sb = new StringBuilder();
        while (!(isSpaceChar(b))) {
            sb.appendCodePoint(b);
            b = readByte();
        }
        return sb.toString();
    }

    static char[] ns(int n) {
        char[] buf = new char[n];
        int b = skip(), p = 0;
        while (p < n && !(isSpaceChar(b))) {
            buf[p++] = (char) b;
            b = readByte();
        }
        return n == p ? buf : Arrays.copyOf(buf, p);
    }

    static int ni() {
        int num = 0, b;
        boolean minus = false;
        while ((b = readByte()) != -1 && !((b >= '0' && b <= '9') || b == '-'))
            ;
        if (b == '-') {
            minus = true;
            b = readByte();
        }
        while (true) {
            if (b >= '0' && b <= '9') {
                num = num * 10 + (b - '0');
            } else {
                return minus ? -num : num;
            }
            b = readByte();
        }
    }

    static long nl() {
        long num = 0;
        int b;
        boolean minus = false;
        while ((b = readByte()) != -1 && !((b >= '0' && b <= '9') || b == '-'))
            ;
        if (b == '-') {
            minus = true;
            b = readByte();
        }
        while (true) {
            if (b >= '0' && b <= '9') {
                num = num * 10 + (b - '0');
            } else {
                return minus ? -num : num;
            }
            b = readByte();
        }
    }
}
