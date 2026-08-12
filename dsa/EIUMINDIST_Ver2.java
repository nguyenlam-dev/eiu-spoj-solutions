import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class EIUMINDIST_Ver2 {
    static InputReader reader = new InputReader(System.in);
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) {
        int numberOfIntegers = reader.nextInt();
        int selectKNumbers = reader.nextInt();

        int[] numbers = new int[numberOfIntegers];

        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = reader.nextInt();
        }

        int maxMinDistance = findMaxMinDistanceByBinarySearch(numbers, selectKNumbers);

        System.out.println(maxMinDistance);
    }

    static boolean canPlace(int[] numbers, int k, int minDistance) {
        int count = 1;
        int lastPlace = numbers[0];

        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] - lastPlace >= minDistance) {
                count++;
                lastPlace = numbers[i];
            }

            if (count >= k) {
                return true;
            }
        }

        return false;
    }

    static int findMaxMinDistanceByBinarySearch(int[] numbers, int k) {
        Arrays.sort(numbers);

        int maxMinDistance = 0;

        int low = 0;
        int high = numbers[numbers.length - 1] - numbers[0];

        while (low <= high) {
            int mid = (high + low) / 2;

            if (canPlace(numbers, k, mid)) {
                maxMinDistance = mid;
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return maxMinDistance;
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
