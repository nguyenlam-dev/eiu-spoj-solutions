import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class EILINKED {
    static StringBuilder sb = new StringBuilder();
    static InputReader reader = new InputReader(System.in);

    static class LinkedList<T extends Number> {
        int size = 0;
        double totalSum = 0;

        static private class LinkedNode<U extends Number> {
            U number;
            LinkedNode<U> next;

            public LinkedNode(U number) {
                this.number = number;
            }
        }

        LinkedNode<T> tail = null;
        LinkedNode<T> head = null;

        private int compare(T n1, T n2) {
            long l1 = n1.longValue();
            long l2 = n2.longValue();
            if (l1 != l2) {
                return (l1 < l2 ? -1 : 1);
            }
            return Double.compare(n1.doubleValue(), n2.doubleValue());
        }

        public int size() {
            return size;
        }

        public void add(T number) {
            LinkedNode<T> newNode = new LinkedNode<T>(number);
            if (head == null) {
                head = newNode;
                tail = newNode;
            } else {
                tail.next = newNode;
                tail = newNode;
            }
            size++;
            totalSum += number.doubleValue();
        }

        /**
         * @return -1 if number is not in list
         */
        public int firstIndexOf(T number) {
            LinkedNode<T> current = head;
            int index = 0;
            while (current != null) {
                if (current.number.equals(number)) {
                    return index;
                }
                current = current.next;
                index++;
            }
            return -1;
        }

        /**
         * @return -1 if number is not in list
         */
        public int lastIndexOf(T number) {
            LinkedNode<T> current = head;
            int lastIndex = -1;
            int index = 0;
            while (current != null) {
                if (current.number.equals(number)) {
                    lastIndex = index;
                }
                current = current.next;
                index++;
            }
            return lastIndex;
        }

        /**
         * Remove first occurence of number
         */
        public void removeFirst(T number) {
            if (head == null)
                return;
            if (head.number.equals(number)) {
                totalSum -= head.number.doubleValue();
                head = head.next;
                size--;
                return;
            }
            LinkedNode<T> current = head;
            while (current.next != null) {
                if (current.next.number.equals(number)) {
                    totalSum -= current.next.number.doubleValue();
                    current.next = current.next.next;
                    size--;
                    return;
                }
                current = current.next;
            }
        }

        public void removeAt(int index) {
            if (index < 0 || head == null)
                return;
            if (index == 0) {
                totalSum -= head.number.doubleValue();
                head = head.next;
                size -= 1;
                return;
            }

            LinkedNode<T> current = head;
            int i = 0;
            while (current != null && i < index - 1) {
                current = current.next;
                i++;
            }

            if (current == null || current.next == null) {
                return;
            }
            totalSum -= current.next.number.doubleValue();
            size -= 1;
            current.next = current.next.next;
        }

        public void insertAt(int index, T number) {
            LinkedNode<T> newNode = new LinkedNode<>(number);
            if (index < 0) {
                return;
            }
            if (index == 0) {
                totalSum += number.doubleValue();
                size += 1;
                newNode.next = head;
                head = newNode;
                return;
            }

            LinkedNode<T> current = head;
            int i = 0;
            while (current != null && i < index - 1) {
                current = current.next;
                i++;
            }

            if (current == null) {
                return;
            }
            totalSum += number.doubleValue();
            size += 1;
            newNode.next = current.next;
            current.next = newNode;
        }

        /**
         * @return null if index is out of range
         */
        public T getAt(int index) {
            if (index < 0) {
                return null;
            }
            if (index == 0) {
                if (head != null) {
                    return head.number;
                } else {
                    return null;
                }
            }
            LinkedNode<T> current = head;
            int i = 0;
            while (current != null && i < index) {
                current = current.next;
                i++;
            }

            if (current == null) {
                return null;
            }
            return current.number;
        }

        public double sum() {
            return totalSum;
        }

        public double average() {
            return size == 0 ? 0.0 : totalSum / size;
        }
    }

    public static void main(String[] args) {
        LinkedList<Integer> linkedList = new LinkedList<>();
        int nElements = reader.nextInt();
        int mCommands = reader.nextInt();

        for (int i = 0; i < nElements; i++) {
            linkedList.add(reader.nextInt());
        }

        for (int i = 0; i < mCommands; i++) {
            String part = reader.next();
            if (part.equals("insertAt")) {
                int index = reader.nextInt();
                int value = reader.nextInt();
                linkedList.insertAt(index, value);
            } else if (part.equals("getAt")) {
                int index = reader.nextInt();
                Integer result = linkedList.getAt(index);
                sb.append(result + "\n");
            } else if (part.equals("firstIndexOf")) {
                int number = reader.nextInt();
                Integer index = linkedList.firstIndexOf(number);
                sb.append(index + "\n");
            } else if (part.equals("lastIndexOf")) {
                int number = reader.nextInt();
                Integer index = linkedList.lastIndexOf(number);
                sb.append(index + "\n");
            } else if (part.equals("sum")) {
                double sum = linkedList.sum();
                sb.append(sum + "\n");
            } else if (part.equals("average")) {
                double average = linkedList.average();
                sb.append(average + "\n");
            } else if (part.equals("size")) {
                int size = linkedList.size();
                sb.append(size + "\n");
            } else if (part.equals("removeAt")) {
                int index = reader.nextInt();
                linkedList.removeAt(index);
            } else if (part.equals("removeFirst")) {
                int number = reader.nextInt();
                linkedList.removeFirst(number);
            } else if (part.equals("compare")) {
                int number1 = reader.nextInt();
                int number2 = reader.nextInt();
                Integer result = linkedList.compare(number1, number2);
                sb.append(result + "\n");
            }
        }
        System.out.println(sb);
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
