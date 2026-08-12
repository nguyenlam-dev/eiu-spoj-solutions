import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class EISCH2_Ver2 {
    static InputReader reader = new InputReader(System.in);
    static StringBuilder sb = new StringBuilder();
    static final String[] SCHOLARSHIP_TYPES = { "A", "B", "C" };
    static final double[] SCHOLARSHIP_GROUPS = { 1.0 / 12, 1.0 / 3, 1.0 / 2 };

    public static void main(String[] args) {
        int numberOfStudents = reader.nextInt();
        List<Student> students = new ArrayList<>();
        processInput(students, numberOfStudents);
        sortStudents(students);
        int studentIndex = 0;
        for (int indexScholarship = 0; indexScholarship < SCHOLARSHIP_TYPES.length; indexScholarship++) {
            studentIndex = append(students, SCHOLARSHIP_GROUPS[indexScholarship], SCHOLARSHIP_TYPES[indexScholarship],
                    studentIndex);
        }

        System.out.println(sb);

    }

    static int append(List<Student> students, double scholarshipGroup, String scholarshipType, int studentIndex) {
        Student kthStudent = students.get((int) (students.size() * scholarshipGroup));

        for (; studentIndex < students.size(); studentIndex++) {
            Student currentStudent = students.get(studentIndex);
            if (currentStudent.gpa > kthStudent.gpa) {
                sb.append(currentStudent.toString()).append(" ").append(scholarshipType).append("\n");
            } else {
                break;
            }
        }

        return studentIndex;
    }

    static void processInput(List<Student> students, int numberOfStudents) {
        for (int i = 0; i < numberOfStudents; i++) {
            String name = reader.next();
            int numberOfSubjects = reader.nextInt();

            Student currentStudent = new Student(name, numberOfSubjects);
            for (int j = 0; j < numberOfSubjects; j++) {
                double score = reader.nextDouble();
                currentStudent.addScore(score);
            }

            currentStudent.calculateGPA();
            students.add(currentStudent);
        }
    }

    static void sortStudents(List<Student> students) {
        students.sort((s1, s2) -> {
            int compare = Double.compare(s2.gpa, s1.gpa);
            if (compare == 0) {
                compare = s1.name.compareTo(s2.name);
            }
            return compare;
        });
    }

    static class Student {
        String name;
        int totalSubjects;
        double totalScore = 0;
        double gpa;

        public Student(String name, int totalSubjects) {
            this.name = name;
            this.totalSubjects = totalSubjects;
        }

        void addScore(double score) {
            if (score >= 50) {
                totalScore += score;
            }
        }

        void calculateGPA() {
            if (totalSubjects > 0) {
                gpa = totalScore / totalSubjects;
            } else {
                gpa = 0;
            }
        }

        @Override
        public String toString() {
            return name + " " + String.format("%.2f", gpa);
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
