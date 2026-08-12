import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

class EITASKDIS {
    static InputReader reader = new InputReader(System.in);
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) throws IOException {
        int nPeople = reader.nextInt();
        int mTasks = reader.nextInt();

        PriorityQueue<Person> personsQueue = new PriorityQueue<>((p1, p2) -> {
            var compare = Long.compare(p1.load, p2.load);
            if (compare == 0) {
                compare = p1.index - p2.index;
            }
            return compare;
        });

        for (int i = 0; i < nPeople; i++) {
            personsQueue.add(new Person(i, 0));
        }

        List<Person> persons = new ArrayList<>(personsQueue);

        List<Integer> tasks = createSortedTask(mTasks);

        for (int i = 0; i < mTasks; i++) {
            Person minPerson = personsQueue.poll();
            int task = tasks.get(i);
            minPerson.load += task;
            personsQueue.add(minPerson);
        }

        append(persons);
        System.out.println(sb);
    }

    static class Person {
        int index;
        long load;

        public Person(int index, long load) {
            this.index = index;
            this.load = load;
        }
    }

    static ArrayList<Integer> createSortedTask(int mTasks) {
        ArrayList<Integer> tasks = new ArrayList<>();
        for (int i = 0; i < mTasks; i++) {
            tasks.add(reader.nextInt());
        }
        tasks.sort((t1, t2) -> t2 - t1);
        return tasks;
    }

    static void append(List<Person> persons) {
        for (int i = 0; i < persons.size(); i++) {
            sb.append(persons.get(i).load).append(" ");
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
