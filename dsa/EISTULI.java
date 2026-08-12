import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class EISTULI {
    static InputReader reader = new InputReader(System.in);
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) {
        int nStudents = reader.nextInt();
        int nTopGPA = reader.nextInt();

        List<Student> students = new ArrayList<>();

        for (int index = 0; index < nStudents; index++) {
            long id = reader.nextLong();
            String name = reader.next();
            int nCourses = reader.nextInt();

            double total = 0;
            int passedCourses = 0;

            for (int j = 0; j < nCourses; j++) {
                int score = reader.nextInt();
                if (score >= 50) {
                    total += score;
                    passedCourses++;
                }
            }

            double average = (passedCourses > 0) ? (total / passedCourses) : 0;

            int passCredit = passedCourses * 4;

            students.add(new Student(index, id, name, average, passCredit));

        }
        sortStudentList(students);

        appendTopGPA(students, nTopGPA);

        System.out.println(sb);
    }

    static void appendTopGPA(List<Student> students, int nTopGPA) {
        int i = 0;
        while (i < students.size()) {
            int count = 1;
            double currentAverage = students.get(i).average;

            while (i + count < students.size()
                    && Math.round(currentAverage) == Math.round(students.get(i + count).average)) {
                count++;
            }

            if (count <= nTopGPA) {
                for (int j = 0; j < count; j++) {
                    appendStudent(students.get(i + j));
                }
                nTopGPA -= count;
                i += count;
            } else {
                break;
            }

        }
    }

    static int countEqualAverageStudents(List<Student> students, int index) {
        int count = 0;
        for (int i = index; i < students.size() - 1; i++) {
            Student s1 = students.get(i);
            Student s2 = students.get(i + 1);
            if (s1.average == s2.average) {
                count += 1;
            } else {
                break;
            }
        }
        return count;
    }

    static void appendStudent(Student student) {
        sb.append(student.id).append(" ").append(student.name).append(" ").append(Math.round(student.average))
                .append(" ").append(student.passCredit).append('\n');
    }

    static void sortStudentList(List<Student> students) {
        students.sort((s1, s2) -> {
            int compare = Double.compare(s2.average, s1.average);
            if (compare != 0) {
                return compare;
            }
            return Integer.compare(s1.index, s2.index);
        });
    }

    static class Student {
        int index;
        long id;
        String name;
        double average;
        int passCredit;

        public Student(int index, long id, String name, double average, int passCredit) {
            this.index = index;
            this.id = id;
            this.name = name;
            this.average = average;
            this.passCredit = passCredit;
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
