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

class EIDUPBOD_Ver2 {
    static InputReader reader = new InputReader(System.in);
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) throws IOException {
        var nStudents = reader.nextInt();
        Map<String, BirthDay> dateOfBirths = new HashMap<>();
        for (int i = 0; i < nStudents; i++) {
            var day = reader.nextInt();
            var month = reader.nextInt();
            var year = reader.nextInt();
            String input = day + "/" + month + "/" + year;
            BirthDay birthDay = new BirthDay(day, month, year);
            dateOfBirths.putIfAbsent(input, birthDay);
            dateOfBirths.get(input).count++;
        }
        List<BirthDay> sortedDates = compare(dateOfBirths);
        for (BirthDay birthDay : sortedDates) {
            sb.append(birthDay.toString()).append("\n");
        }
        System.out.println(sb);
    }

    static List<BirthDay> compare(Map<String, BirthDay> dateOfBirths) {
        List<BirthDay> list = new ArrayList<>(dateOfBirths.values());
        list.sort((e1, e2) -> {
            int compare = e1.year - e2.year;
            if (compare == 0) {
                compare = e1.month - e2.month;
            }
            if (compare == 0) {
                compare = e1.day - e2.day;
            }
            return compare;
        });
        return list;
    }

    static class BirthDay {
        int day;
        int month;
        int year;
        int count;

        public BirthDay(int day, int month, int year) {
            this.day = day;
            this.month = month;
            this.year = year;
            this.count = 0;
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
            string += year + " " + count + "\n";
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
