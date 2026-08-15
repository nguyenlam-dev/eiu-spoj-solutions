import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class EIUMINDIST_VER1 {
    static InputReader reader = new InputReader(System.in);
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) {
        int numberOfIntegers = reader.nextInt();
        int numberOfSelection = reader.nextInt();
        process(numberOfIntegers, numberOfSelection);
    }

    static void process(int numberOfIntegers, int numberOfSelection) {
        int[] integers = createArray(numberOfIntegers);

        Arrays.sort(integers);

        int largestMinDifference = findLargestMinDiff(integers, numberOfIntegers, numberOfSelection);

        System.out.println(largestMinDifference);
    }

    static int[] createArray(int numberOfIntegers) {
        int[] array = new int[numberOfIntegers];
        for (int i = 0; i < array.length; i++) {
            array[i] = reader.nextInt();
        }
        return array;
    }

    static int[] selectKIntegers(int[] integers, int numberOfSelection, int integerIndex) {
        int[] kIntegers = new int[numberOfSelection];
        for (int count = 0; count < numberOfSelection; count++) {
            kIntegers[count] = integers[integerIndex++];
        }
        return kIntegers;
    }

    static boolean isDiffLessThanMinDiff(int diff, int minDiff) {
        if (diff < minDiff) {
            return true;
        }
        return false;
    }

    static int executeFindMinLoop(int[] kIntegers, int minDiff) {
        for (int assignedIndex = 1; assignedIndex < kIntegers.length; assignedIndex++) {
            for (int checkingIndex = 0; checkingIndex < assignedIndex; checkingIndex++) {
                int currentNumber = kIntegers[assignedIndex];
                int comparedNumber = kIntegers[checkingIndex];

                int diff = currentNumber - comparedNumber;

                if (isDiffLessThanMinDiff(diff, minDiff)) {
                    minDiff = diff;
                }
            }
        }
        return minDiff;
    }

    static int findMinimumDifference(int[] kIntegers, int integerIndex) {
        int minDiff = Integer.MAX_VALUE;
        minDiff = executeFindMinLoop(kIntegers, minDiff);
        return minDiff;
    }

    static int findLargestMinDiff(int[] integers, int numberOfIntegers, int numberOfSelection) {
        int integerIndex = 0;
        int largestMinDiff = Integer.MIN_VALUE;

        while (integerIndex + numberOfSelection <= numberOfIntegers) {
            int[] kIntegers = selectKIntegers(integers, numberOfSelection, integerIndex);

            int minDiff = findMinimumDifference(kIntegers, integerIndex);

            if (largestMinDiff < minDiff) {
                largestMinDiff = minDiff;
            }

            integerIndex += 1;
        }

        return largestMinDiff;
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
    }
}
