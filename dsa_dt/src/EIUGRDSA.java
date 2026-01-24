import java.io.*;
import java.util.*;

class EIUGRDSA {
    static InputReader reader = new InputReader(System.in);
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) {
        int numberOfStudents = reader.nextInt();
        int numberOfProblems = reader.nextInt();
        int numberOfSubmissions = reader.nextInt();
        evaluateStudentSubmissions(numberOfStudents, numberOfProblems, numberOfSubmissions);
        System.out.print(sb);
    }

    static void evaluateStudentSubmissions(int numberOfStudents, int numberOfProblems, int numberOfSubmissions) {
        Map<Long, Student> studentsById = createStudentsById(numberOfStudents);
        Set<Integer> codes = createProblemCodes(numberOfProblems);

        handleAllSubmissions(studentsById, codes, numberOfSubmissions);

        List<Student> students = new ArrayList<>(studentsById.values());
        sortStudents(students);

        appendAllStudents(students, numberOfProblems);
    }

    static HashMap<Long, Student> createStudentsById(int nStudents) {
        HashMap<Long, Student> studentsById = new HashMap<>();
        for (int i = 0; i < nStudents; i++) {
            long id = reader.nextLong();
            studentsById.put(id, new Student(id));
        }
        return studentsById;
    }

    static HashSet<Integer> createProblemCodes(int numberOfProblems) {
        HashSet<Integer> codes = new HashSet<>();
        for (int i = 0; i < numberOfProblems; i++) {
            int code = reader.nextInt();
            codes.add(code);
        }
        return codes;
    }

    static void handleSingleSubmission(Map<Long, Student> studentsById, long id, int code, int score) {
        Student student = studentsById.get(id);
        int currentScore = student.getScoreForProblem(code);
        if (score > currentScore) {
            student.setExerciseScore(code, score);
        }
    }

    static void handleAllSubmissions(Map<Long, Student> studentsById, Set<Integer> codes, int numberOfSubmissions) {
        for (int i = 0; i < numberOfSubmissions; i++) {
            long id = reader.nextLong();
            int code = reader.nextInt();
            int score = reader.nextInt();

            if (!codes.contains(code)) {
                continue;
            }

            handleSingleSubmission(studentsById, id, code, score);
        }
    }

    static final Comparator<Student> STUDENT_COMPARATOR = (s1, s2) -> {
        return Long.compare(s1.id, s2.id);
    };

    static void sortStudents(List<Student> students) {
        students.sort(STUDENT_COMPARATOR);
    }

    static void appendStudent(Student student) {
        sb.append(student).append("\n");
    }

    static void appendAllStudents(List<Student> students, int numberOfProblems) {
        for (Student student : students) {
            student.calculateAverage(numberOfProblems);
            appendStudent(student);
        }
    }

    static class Student {
        Map<Integer, Integer> scoresByCode = new HashMap<>();
        int average;
        long id;

        public Student(long id) {
            this.id = id;
        }

        public void setExerciseScore(int code, int score) {
            scoresByCode.put(code, score);
        }

        public int getScoreForProblem(int code) {
            return scoresByCode.getOrDefault(code, 0);
        }

        public void calculateAverage(int numberOfProblems) {
            double totalScore = 0;
            for (Integer code : scoresByCode.keySet()) {
                totalScore += scoresByCode.get(code);
            }
            average = (int) (totalScore / numberOfProblems);
        }

        public int getAverage() {
            return average;
        }

        @Override
        public String toString() {
            return id + " " + average;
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
