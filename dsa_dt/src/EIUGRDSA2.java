import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.StringTokenizer;

class EIUGRDSA2 {
    static InputReader reader = new InputReader(System.in);
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) {
        int numberOfStudents = reader.nextInt();
        int numberOfProblems = reader.nextInt();
        int numberOfSubmissions = reader.nextInt();

        Map<Long, Student> studentsById = createStudentsById(numberOfStudents);

        Set<Integer> codes = createCodeSet(numberOfProblems);

        handleSubmissions(studentsById, codes, numberOfSubmissions);

        computeAverages(studentsById, numberOfProblems);

        List<Student> students = new ArrayList<>(studentsById.values());

        sortStudents(students);

        appendAllStudents(students);

        System.out.print(sb);
    }

    static HashMap<Long, Student> createStudentsById(int numberOfStudents) {
        HashMap<Long, Student> studentMap = new HashMap<>();
        for (int i = 0; i < numberOfStudents; i++) {
            long id = reader.nextInt();
            Student student = new Student(id);
            studentMap.put(id, student);
        }
        return studentMap;
    }

    static HashSet<Integer> createCodeSet(int numberOfProblems) {
        HashSet<Integer> codes = new HashSet<>();
        for (int i = 0; i < numberOfProblems; i++) {
            int code = reader.nextInt();
            codes.add(code);
        }
        return codes;
    }

    static void processSubmission(Map<Long, Student> studentMap, long id, int code, int score) {
        Student student = studentMap.get(id);
        int currentScore = student.exerciseMap.getOrDefault(code, 0);

        if (score > currentScore) {
            student.updateExerciseScore(code, score);
        }
        student.numberOfSubmissions += 1;
    }

    static void handleSubmissions(Map<Long, Student> studentMap, Set<Integer> codes, int numberOfSubmissions) {
        for (int i = 0; i < numberOfSubmissions; i++) {
            long id = reader.nextLong();
            int code = reader.nextInt();
            int score = reader.nextInt();

            if (!codes.contains(code)) {
                continue;
            }

            processSubmission(studentMap, id, code, score);
        }
    }

    static void computeAverages(Map<Long, Student> studentsById, int numberOfProblems) {
        for (Student student : studentsById.values()) {
            student.calculateAverage(numberOfProblems);
        }
    }

    static final Comparator<Student> STUDENT_COMPARATOR = (s1, s2) -> {
        int compare = Integer.compare(s2.average, s1.average);
        if (compare == 0) {
            compare = Integer.compare(s1.numberOfSubmissions, s2.numberOfSubmissions);
            if (compare == 0) {
                compare = Long.compare(s1.id, s2.id);
            }
        }
        return compare;
    };

    static void sortStudents(List<Student> students) {
        students.sort(STUDENT_COMPARATOR);
    }

    static void appendStudent(Student student) {
        sb.append(student.toString());
    }

    static void appendAllStudents(List<Student> students) {
        for (Student student : students) {
            appendStudent(student);
        }
    }

    static class Student {
        long id;
        int average;
        int numberOfSubmissions;
        Map<Integer, Integer> exerciseMap = new HashMap<>();

        public Student(long id) {
            this.id = id;
        }

        public void updateExerciseScore(int code, int score) {
            exerciseMap.put(code, score);
        }

        public void calculateAverage(int nProblems) {
            double total = 0;
            for (int score : exerciseMap.values()) {
                total += score;
            }
            average = (int) (total / nProblems);
        }

        @Override
        public String toString() {
            return id + " " + average + " " + numberOfSubmissions + "\n";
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
