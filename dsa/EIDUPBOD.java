import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;

class EIDUPBOD {
    static InputReader reader = new InputReader(System.in);
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) throws IOException {
        var nStudents = reader.nextInt();
        Map<String, Integer> dateOfBirths = new HashMap<>();
        for (int i = 0; i < nStudents; i++) {
            var day = reader.nextInt();
            var month = reader.nextInt();
            var year = reader.nextInt();
            String input = formattedInput(day, month, year);
            dateOfBirths.put(input, dateOfBirths.getOrDefault(input, 0) + 1);
        }
        List<String> sortedDates = compare(dateOfBirths);
        append(dateOfBirths, sortedDates);
        System.out.println(sb);
    }

    static String formattedInput(int day, int month, int year) {
        String string;
        if (day < 10) {
            string = "0" + day + "/";
        } else {
            string = day + "/";
        }
        if (month < 10) {
            string += "0" + month + "/";
        } else {
            string += month + "/";
        }
        string += year;
        return string;
    }

    static void append(Map<String, Integer> dateOfBirths, List<String> sortedDates) {
        for (String sortedDate : sortedDates) {
            sb.append(sortedDate).append(" ").append(dateOfBirths.get(sortedDate)).append("\n");
        }
    }

    static List<String> compare(Map<String, Integer> dateOfBirths) {
        List<String> list = new ArrayList<>(dateOfBirths.keySet());
        list.sort((e1, e2) -> {
            String[] date1 = e1.split("/");
            String[] date2 = e2.split("/");
            int compare = Integer.compare(Integer.parseInt(date1[2]), Integer.parseInt(date2[2]));
            if (compare == 0) {
                compare = Integer.compare(Integer.parseInt(date1[1]), Integer.parseInt(date2[1]));
            }
            if (compare == 0) {
                compare = Integer.compare(Integer.parseInt(date1[0]), Integer.parseInt(date2[0]));
            }
            return compare;
        });
        return list;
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
