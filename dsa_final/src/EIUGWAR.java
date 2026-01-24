import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.Stack;
import java.util.StringTokenizer;
import java.util.TreeMap;

class EIUGWAR {
    static InputReader reader = new InputReader(System.in);
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) throws Exception {
        int numberOfWarships = reader.nextInt();
        int numberOfRegions = reader.nextInt();

        Map<Integer, Integer> shipsByCode = createShipsByCode(numberOfWarships);

        TreeMap<Integer, Integer> resultsByRegionCode = new TreeMap<>();
        for (int i = 0; i < numberOfRegions; i++) {
            int regionCode = reader.nextInt();
            int numberOfShipsInRegion = reader.nextInt();
            int[] ships = new int[numberOfShipsInRegion];

            for (int j = 0; j < ships.length; j++) {
                ships[j] = reader.nextInt();
            }

            Stack<Integer> stacks = new Stack<>();
            for (int ship : ships) {
                while (!stacks.isEmpty() && (stacks.peek() > 0) != (ship > 0)) {
                    int top = stacks.peek();
                    int strength1 = shipsByCode.get(top);
                    int strength2 = shipsByCode.get(ship);

                    if (strength1 == strength2) {
                        ship = 0;
                        stacks.pop();
                        break;
                    } else if (strength1 > strength2) {
                        ship = 0;
                        break;
                    } else {
                        stacks.pop();
                    }
                }

                if (ship != 0) {
                    stacks.push(ship);
                }
            }

            int our = 0;
            int enemy = 0;
            for (Integer stack : stacks) {
                if (stack > 0) {
                    our += 1;
                } else {
                    enemy += 1;
                }
            }

            int result;
            if (our > enemy) {
                result = 1;
            } else if (our < enemy) {
                result = 2;
            } else {
                result = 0;
            }

            resultsByRegionCode.put(regionCode, result);
        }

        for (Integer code : resultsByRegionCode.keySet()) {
            int result = resultsByRegionCode.get(code);
            sb.append(code).append(" ").append(result).append("\n");
        }

        System.out.println(sb);
    }

    static HashMap<Integer, Integer> createShipsByCode(int numberOfWarships) {
        HashMap<Integer, Integer> shipsByCode = new HashMap<>();
        for (int i = 0; i < numberOfWarships; i++) {
            int code = reader.nextInt();
            int strength = reader.nextInt();
            shipsByCode.put(code, strength);
        }
        return shipsByCode;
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
