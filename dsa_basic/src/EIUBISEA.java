import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class EIUBISEA {
    static InputReader reader = new InputReader(System.in);
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) {
        int nNumbers = reader.nextInt();
        int nChecks = reader.nextInt();

        List<Integer> integers = createNumberList(nNumbers);

        integers.sort((n1, n2) -> Integer.compare(n1, n2));

        executeChecks(integers, nChecks);

        System.out.println(sb);
    }

    static ArrayList<Integer> createNumberList(int nNumbers) {
        ArrayList<Integer> integers = new ArrayList<>();
        for (int i = 0; i < nNumbers; i++) {
            integers.add(reader.nextInt());
        }
        return integers;
    }

    static void executeChecks(List<Integer> integers, int nChecks) {
        for (int i = 0; i < nChecks; i++) {
            int target = reader.nextInt();
            int result = binarySearch(integers, target, 0, integers.size() - 1);
            sb.append(result).append(" ");
        }
    }

    static int binarySearch(List<Integer> integers, int target, int start, int end) {
        if (start > end) {
            return -1;
        }

        int middle = (int) Math.floor((start + end) / 2);

        if (integers.get(middle) == target) {
            // không xài '==' vì integers.get(index) là 1 đối tượng Integer (wrapped) chứ
            // không phải số
            // int nên máy sẽ không so sánh được 2 số có bằng nhau hay không
            // Note: vì đang dùng List<Integer>
            while (middle > 0 && integers.get(middle - 1).equals(integers.get(middle))) { //
                middle--;
            }
            return middle;
        }

        if (integers.get(middle) < target) {
            return binarySearch(integers, target, middle + 1, end);
        }

        if (integers.get(middle) > target) {
            return binarySearch(integers, target, start, middle - 1);
        }

        return -1;
    }

    static class InputReader {
        StringTokenizer tokenizer;
        BufferedReader reader;
        String token;
        String temp;

        public InputReader(InputStream stream) {
            tokenizer = null;
            reader = new BufferedReader(new InputStreamReader(stream));
        }

        public InputReader(FileInputStream stream) {
            tokenizer = null;
            reader = new BufferedReader(new InputStreamReader(stream));
        }

        public String nextLine() throws IOException {
            return reader.readLine();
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
                }
            }
            return tokenizer.nextToken();
        }

        public double nextDouble() {
            return Double.parseDouble(next());
        }

        public int nextInt() {
            return Integer.parseInt(next());
        }

        public long nextLong() {
            return Long.parseLong(next());
        }

        public float nextFloat() {
            return Float.parseFloat(next());
        }

    }
}
