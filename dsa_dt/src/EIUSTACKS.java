import java.io.*;
import java.util.*;

// First-In Last-Out: Vào đầu ra cuối
class EIUSTACKS {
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

        // Your code here
        Object[] data;
        int lastIndex = 0;
        int capacity;

        public ArrayStack(int capacity) {
            data = new Object[capacity];
            this.capacity = capacity;
        }

        public int count() {
            return lastIndex;
        }

        public double sum() {
            double total = 0;
            for (int i = 0; i < lastIndex; i++) {
                @SuppressWarnings("unchecked")
                T item = (T) data[i];
                total += item.doubleValue();
            }
            return total;
        }

        public double average() {
            if (lastIndex == 0)
                return 0.0;
            return sum() / lastIndex;
        }

        /**
         * @description: When stack is full => override the earliest added item
         */
        public void push(T item) {
            if (lastIndex < capacity) {
                data[lastIndex] = item;
                lastIndex++;
            } else {
                for (int i = 1; i < data.length; i++) {
                    data[i - 1] = data[i];
                }
                data[capacity - 1] = item;
            }
        }

        /**
         * @return: return and remove top item, or null when stack is empty
         */
        public T pop() {
            if (lastIndex == 0) {
                return null;
            }
            @SuppressWarnings("unchecked")
            T item = (T) data[lastIndex - 1];
            data[lastIndex - 1] = null;
            lastIndex--;
            return item;
        }

        /**
         * @return: return top item, or null when stack is empty
         */
        @SuppressWarnings("unchecked")
        public T peek() {
            if (lastIndex == 0) {
                return null;
            }
            return (T) data[lastIndex - 1];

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
