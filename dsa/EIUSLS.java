import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class EIUSLS {
    static InputReader reader = new InputReader(System.in);
    static StringBuilder sb = new StringBuilder();

    static class Student {
        String name;
        double average;

        public Student(String name, double average) {
            this.name = name;
            this.average = average;
        }

        public double getAverage() {
            return average;
        }
    }

    public static void main(String[] args) {
        int nStudents = reader.nextInt();
        List<Student> students = new ArrayList<>();

        for (int i = 0; i < nStudents; i++) {
            String name = reader.next();
            int mCourse = reader.nextInt();
            double average = calculateAverage(mCourse);
            students.add(new Student(name, average));
        }

        students.sort((e1, e2) -> Double.compare(e2.average, e1.average));

        if (!students.isEmpty()) {
            sb.append(students.get(0).name).append("\n");
        }
        if (students.size() > 1) {
            sb.append(students.get(1).name);
        }
        System.out.print(sb);
    }

    static double calculateAverage(int mCourse) {
        double total = 0;
        for (int i = 0; i < mCourse; i++) {
            total += reader.nextInt();
        }
        return total / mCourse;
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
