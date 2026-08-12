import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class EISCHSH {
    static InputReader reader = new InputReader(System.in);
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) {
        int nStudents = reader.nextInt();
        int topK = reader.nextInt();

        List<Student> students = createStudentList(nStudents);

        sortStudentList(students);

        appendTopStudents(students, topK);

        System.out.println(sb);
    }

    static void sortStudentList(List<Student> students) {
        students.sort((s1, s2) -> {
            int compare = Double.compare(s2.average, s1.average);
            if (compare == 0) {
                compare = Long.compare(s1.id, s2.id);
            }
            return compare;
        });
    }

    static void appendTopStudents(List<Student> students, int topK) {
        if (students.isEmpty()) {
            return;
        }

        int rank = 1;
        int currentRankPosition = 1;
        int index = 0;

        appendStudent(rank, students.get(index));
        index++;
        currentRankPosition++;

        while (index < students.size()) {
            Student previous = students.get(index - 1);
            Student current = students.get(index);

            if (current.average < 50)
                break;

            if (Double.compare(current.average, previous.average) != 0) {
                rank = currentRankPosition;
            }

            if (rank > topK)
                break;

            appendStudent(rank, current);

            index++;
            currentRankPosition++;
        }

    }

    static void appendStudent(int rank, Student student) {
        sb.append(rank).append(" ").append(student.id).append(" ").append(student.name).append(" ")
                .append(Math.round(student.average))
                .append('\n');
    }

    static ArrayList<Student> createStudentList(int nStudents) {
        ArrayList<Student> students = new ArrayList<>();
        for (int i = 0; i < nStudents; i++) {
            long id = reader.nextLong();
            String name = reader.next();
            int nCourses = reader.nextInt();
            double average = calculateAverage(nCourses);
            students.add(new Student(id, name, average));
        }
        return students;
    }

    static double calculateAverage(int nCourses) {
        double total = 0;
        int passedCourses = 0;
        for (int j = 0; j < nCourses; j++) {
            int score = reader.nextInt();
            if (score >= 50) {
                total += score;
                passedCourses++;
            }
        }
        return passedCourses == 0 ? 0.0 : total / passedCourses;

    }

    static class Student {
        long id;
        String name;
        double average;

        public Student(long id, String name, double average) {
            this.id = id;
            this.name = name;
            this.average = average;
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
