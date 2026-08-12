import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class EISCH2_Wrong {
    static InputReader reader = new InputReader(System.in);
    static StringBuilder sb = new StringBuilder();

    static final double SCHOLARSHIP_A_GROUP = 1.0 / 12;
    static final double SCHOLARSHIP_B_GROUP = 1.0 / 3;
    static final double SCHOLARSHIP_C_GROUP = 1.0 / 2;

    public static void main(String[] args) {
        int numberOfStudents = reader.nextInt();
        List<Student> students = createStudents(numberOfStudents);
        sortStudents(students);
        outputStudents(students, numberOfStudents);
    }

    static void outputStudents(List<Student> students, int numberOfStudents) {
        if (students.isEmpty()) {
            return;
        }

        int aQuota = (int) (numberOfStudents * SCHOLARSHIP_A_GROUP);
        int bQuota = (int) (numberOfStudents * SCHOLARSHIP_B_GROUP) - aQuota;
        int cQuota = (int) (numberOfStudents * SCHOLARSHIP_C_GROUP) - aQuota - bQuota;

        int studentIndex = 0;

        studentIndex = appendScholarshipGroup(students, studentIndex, aQuota, 'A');
        studentIndex = appendScholarshipGroup(students, studentIndex, bQuota, 'B');
        studentIndex = appendScholarshipGroup(students, studentIndex, cQuota, 'C');

        System.out.println(sb);
    }

    static int appendScholarshipGroup(List<Student> students, int studentIndex, int quota, char type) {
        for (int appendCount = 0; appendCount < quota; appendCount++) {
            Student student = students.get(studentIndex++);
            sb.append(student.name).append(' ').append(String.format("%.2f", student.gpa)).append(' ').append(type)
                    .append('\n');
        }
        return studentIndex;
    }

    static int countEqualGpaStudents(int index, List<Student> students) {
        int count = 1;
        double currentGPA = students.get(index).gpa;
        while (index + count < students.size()) {
            double compareGPA = students.get(index + count).gpa;
            if (currentGPA == compareGPA) {
                count++;
            } else {
                break;
            }
        }
        return count;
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

    static ArrayList<Student> createStudents(int numberOfStudents) {
        ArrayList<Student> students = new ArrayList<>();

        for (int i = 0; i < numberOfStudents; i++) {
            String studentName = reader.next();
            int numberOfSubjects = reader.nextInt();
            Student currentStudent = new Student(studentName, numberOfSubjects);

            addPassedScores(currentStudent, numberOfSubjects);
            currentStudent.calculateGPA();

            students.add(currentStudent);
        }

        return students;
    }

    static void addPassedScores(Student student, int totalSubjectsTaken) {
        for (int i = 0; i < totalSubjectsTaken; i++) {
            double score = reader.nextDouble();
            student.addScore(score);
        }
    }

    static class Student {
        String name;
        int totalSubjects;
        double totalScore = 0;
        double gpa = 0;

        public Student(String name, int totalSubjects) {
            this.name = name;
            this.totalSubjects = totalSubjects;
        }

        public void addScore(double score) {
            if (score >= 50) {
                totalScore += score;
            }
        }

        public void calculateGPA() {
            if (totalSubjects > 0) {
                gpa = totalScore / totalSubjects;
            } else {
                gpa = 0;
            }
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
