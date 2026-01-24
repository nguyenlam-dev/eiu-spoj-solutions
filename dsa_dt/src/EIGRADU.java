import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class EIGRADU {
    static InputReader reader = new InputReader(System.in);
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) throws IOException {
        int nStudents = reader.nextInt();
        int minCreditNumber = reader.nextInt();
        List<Student> students = new ArrayList<>();
        for (int i = 0; i < nStudents; i++) {
            students.add(createStudent());
        }
        sortList(students);
        append(students, minCreditNumber);
        System.out.println(sb);
    }

    static List<Student> sortList(List<Student> students) {
        students.sort((s1, s2) -> {
            int compare = Double.compare(s2.average, s1.average);
            if (compare == 0) {
                return Long.compare(s1.id, s2.id);
            }
            return compare;
        });
        return students;
    }

    static void append(List<Student> students, int minCreditNumber) {
        for (Student student : students) {
            if (student.passCredits >= minCreditNumber) {
                sb.append(student.id).append(" ").append(student.name).append(" ").append(student.average)
                        .append("\n");
            }
        }
    }

    static Student createStudent() {
        long id = reader.nextLong();
        String name = reader.next();
        int courseNumber = reader.nextInt();

        if (courseNumber == 0) {
            return new Student(id, name, 0, 0);
        }

        int total = 0;
        int passCredits = 0;
        int count = 0;

        for (int j = 0; j < courseNumber; j++) {
            int score = reader.nextInt();
            if (score >= 50) {
                total += score;
                passCredits += 4;
                count += 1;
            }
        }

        if (count == 0) {
            return new Student(id, name, 0, passCredits);
        }

        return new Student(id, name, total / count, passCredits);
    }

    static class Student {
        long id;
        String name;
        int average;
        int passCredits;

        public Student(long id, String name, int average, int passCredits) {
            this.id = id;
            this.name = name;
            this.average = average;
            this.passCredits = passCredits;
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
