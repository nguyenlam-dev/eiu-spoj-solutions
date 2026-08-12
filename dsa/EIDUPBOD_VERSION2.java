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

class EIDUPBOD_VERSION2 {
    static InputReader reader = new InputReader(System.in);
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) {
        int numberOfStudents = reader.nextInt();

        Map<Date, Integer> occurTimesByDate = new HashMap<>();
        for (int i = 0; i < numberOfStudents; i++) {
            int day = reader.nextInt();
            int month = reader.nextInt();
            int year = reader.nextInt();
            Date date = new Date(day, month, year);
            occurTimesByDate.put(date, occurTimesByDate.getOrDefault(date, 0) + 1);
        }

        List<Date> dates = new ArrayList<>(occurTimesByDate.keySet());
        dates.sort((d1, d2) -> {
            int compare = d1.year - d2.year;
            if (compare == 0) {
                compare = d1.month - d2.month;
            }
            if (compare == 0) {
                compare = d1.day - d2.day;
            }
            return compare;
        });

        for (Date date : dates) {
            sb.append(date.toString()).append(" ").append(occurTimesByDate.get(date)).append("\n");
        }

        System.out.println(sb);
    }

    static class Date {
        int day;
        int month;
        int year;

        public Date(int day, int month, int year) {
            this.day = day;
            this.month = month;
            this.year = year;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }

            Date otherDate = (Date) obj;
            return (this.day == otherDate.day) && (this.month == otherDate.month) && this.year == (otherDate.year);
        }

        @Override
        public int hashCode() {
            return day + month + year;
        }

        @Override
        public String toString() {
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
