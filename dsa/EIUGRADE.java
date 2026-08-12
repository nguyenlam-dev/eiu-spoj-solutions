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

class EIUGRADE {
    static InputReader reader = new InputReader(System.in);
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) {
        int nInteger = reader.nextInt();
        Map<Integer, Student> students = new HashMap<>();

        for (int i = 0; i < nInteger; i++) {
            int irn = reader.nextInt();
            String courseCode = reader.next();
            double score = reader.nextDouble();
            Student student = new Student(irn, courseCode);
            if (students.containsKey(irn)) {
                students.get(irn).addGrade(score);
            } else {
                student.addGrade(score);
                students.put(irn, student);
            }
        }

        List<Student> studentList = new ArrayList<>(students.values());
        studentList.sort((s1, s2) -> {
            long compare = Double.compare(s2.average, s1.average);
            if (compare == 0) {
                compare = Integer.compare(s1.irn, s2.irn);
            }
            return (int) compare;
        });

        appendStudents(studentList);
        System.out.println(sb);
    }

    static void appendStudents(List<Student> students) {
        for (Student student : students) {
            sb.append(student.toString()).append("\n");
        }
    }

    static class Student {
        int irn;
        String courseCode;
        double average;
        double totalGrade;
        int nSubject;

        public Student(int irn, String courseCode) {
            this.irn = irn;
            this.courseCode = courseCode;
        }

        public double getTotalGrade() {
            return totalGrade;
        }

        void addGrade(double grade) {
            this.totalGrade += grade;
            nSubject += 1;
            average = totalGrade / nSubject;
        }

        @Override
        public String toString() {
            String string = String.format(irn + " " + "%.3f", average);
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