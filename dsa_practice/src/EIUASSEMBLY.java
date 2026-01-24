import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class EIUASSEMBLY {
    static InputReader reader = new InputReader(System.in);
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) throws Exception {
        int numberOfTestCases = reader.nextInt();

        for (int i = 0; i < numberOfTestCases; i++) {
            int numberOfRobots = reader.nextInt();
            long budget = reader.nextLong();

            List<Robot> robots = new ArrayList<>();

            for (int j = 0; j < numberOfRobots; j++) {
                long currentSpeed = reader.nextLong();
                long upgradeCost = reader.nextLong();

                robots.add(new Robot(currentSpeed, upgradeCost));
            }

            long maxPossibleProducts = findMaxProducts(budget, robots);
            sb.append(maxPossibleProducts).append("\n");
        }

        System.out.println(sb);
    }

    static long findHigh(long budget, List<Robot> robots) {
        long maxPossibleSpeed = 0;

        for (Robot robot : robots) {
            long maxSpeedEachProduct = robot.getCurrentSpeed() + budget / robot.getUpgradeCost();

            if (maxPossibleSpeed < maxSpeedEachProduct) {
                maxPossibleSpeed = maxSpeedEachProduct;
            }
        }

        return maxPossibleSpeed;
    }

    static long findMaxProducts(long budget, List<Robot> robots) {
        if (robots.isEmpty()) {
            return 0;
        }

        long low = robots.stream().mapToLong(r -> r.currentSpeed).min().orElse(0);
        long high = findHigh(budget, robots);
        long maxNumberOfProducts = 0;

        while (low <= high) {
            long middle = (high + low) / 2;
            long cost = 0;

            for (Robot robot : robots) {
                cost += Math.max(0, middle - robot.getCurrentSpeed()) * robot.getUpgradeCost();
                if (cost > budget) {
                    break;
                }
            }

            if (cost <= budget) {
                maxNumberOfProducts = middle;
                low = middle + 1;
            } else {
                high = middle - 1;
            }
        }

        return maxNumberOfProducts;
    }

    static class Robot {
        private long currentSpeed;
        private long upgradeCost;

        public Robot(long currentSpeed, long upgradeCost) {
            this.currentSpeed = currentSpeed;
            this.upgradeCost = upgradeCost;
        }

        public long getCurrentSpeed() {
            return currentSpeed;
        }

        public long getUpgradeCost() {
            return upgradeCost;
        }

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
