import java.io.*;
import java.util.*;

// First-In Last-Out: Vào đầu ra cuối
class EIUSTACK {
    static InputReader reader = new InputReader(System.in);
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) throws IOException {
        int nSize = reader.nextInt();
        int nInteger = reader.nextInt();
        int nCommands = reader.nextInt();

        ArrayStack<Integer> stack = new ArrayStack<>(nSize);
        for (int i = 0; i < nInteger; i++) {
            stack.push(reader.nextInt());
        }
        for (int i = 0; i < nCommands; i++) {
            String cmd = reader.next();
            switch (cmd) {
                case "push":
                    int number = reader.nextInt();
                    stack.push(number);
                    break;
                case "pop":
                    sb.append(stack.pop()).append("\n");
                    break;
                case "peek":
                    sb.append(stack.peek()).append("\n");
                    break;
                case "average":
                    sb.append(stack.average()).append("\n");
                    break;
                case "sum":
                    sb.append(stack.sum()).append("\n");
                    break;
                case "count":
                    sb.append(stack.count()).append("\n");
                    break;
            }
        }
        System.out.println(sb);
    }

    static class ArrayStack<T extends Number> {
        Object[] data;
        int capacity;
        int size = 0;
        int start = 0;

        public ArrayStack(int capacity) {
            this.capacity = capacity;
            data = new Object[capacity];
        }

        public int count() {
            return size;
        }

        public double sum() {
            double total = 0;
            for (int i = 0; i < size; i++) {
                @SuppressWarnings("unchecked")
                T item = (T) data[(start + i) % capacity];
                total += item.doubleValue();
            }
            return total;
        }

        public double average() {
            if (size == 0) {
                return 0;
            }
            return sum() / size;
        }

        /**
         * @description: When stack is full => override the earliest added item
         */
        public void push(T item) {
            if (size < capacity) {
                data[(start + size) % capacity] = item;
                size++;
            } else {
                data[start] = item;
                start = (start + 1) % capacity;
            }
        }

        /**
         * @return: return and remove top item, or null when stack is empty
         */
        public T pop() {
            if (size == 0) {
                return null;
            }
            int index = (start + size - 1) % capacity;
            @SuppressWarnings("unchecked")
            T item = (T) data[index];
            data[index] = null;
            size--;
            return item;
        }

        /**
         * @return: return top item, or null when stack is empty
         */
        @SuppressWarnings("unchecked")
        public T peek() {
            if (size == 0) {
                return null;
            }
            int index = (start + size - 1) % capacity;
            T item = (T) data[index];
            return item;
        }

    }

    public static class InputReader {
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
