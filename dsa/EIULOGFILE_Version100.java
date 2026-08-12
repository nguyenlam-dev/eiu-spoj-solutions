import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

import java.util.*;

class EIULOGFILE_Version100 {
    static InputReader sc = new InputReader();

    public static void main(String[] args) {
        int n = sc.nextInt();
        long[] log = input(n);
        long count = 0;
        int j = 0;
        Arrays.sort(log);

        for (int i = 0; i < log.length; i++) {
            while (j < log.length && log[j] - log[i] <= 600000) {
                j++;
            }
            count += (j - i - 1);

        }
        System.out.println(count);
    }

    public static long[] input(int n) {
        long[] a = new long[n];
        for (int i = 0; i < a.length; i++) {
            a[i] = sc.nextLong();
        }
        return a;
    }

    static class InputReader {
        BufferedReader reader;
        StringTokenizer tokenizer;

        public InputReader() {
            reader = new BufferedReader(new InputStreamReader(System.in));
            tokenizer = null;
        }

        public String next() {
            while (tokenizer == null || !tokenizer.hasMoreTokens()) {
                try {
                    tokenizer = new StringTokenizer(reader.readLine());
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            return tokenizer.nextToken();
        }

        public int nextInt() {
            return Integer.parseInt(next());
        }

        public long nextLong() {
            return Long.parseLong(next());
        }
    }

}