import java.io.IOException;
import java.util.Scanner;

class EILINKEA {
    static Scanner scanner = new Scanner(System.in);
    static StringBuilder sb = new StringBuilder();

    static class LinkedList<T extends Number> {

        static private class LinkedNode<U extends Number> {
            U number;
            LinkedNode<U> next;

            public LinkedNode(U number) {
                this.number = number;
            }
        }

        LinkedNode<T> head = null;

        public void insertAt(int index, T number) {
            LinkedNode<T> newNode = new LinkedNode<>(number);
            if (index < 0) {
                return;
            }
            if (index == 0) {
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

            newNode.next = current.next;
            current.next = newNode;
        }

        public T getAt(int index) {
            if (index < 0) {
                return null;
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

        @SuppressWarnings("unused")
        public static void main(String[] args) throws IOException {
            LinkedList<Integer> linkedList = new LinkedList<>();
            int zero = scanner.nextInt();
            int commands = scanner.nextInt();
            scanner.nextLine();
            for (int i = 0; i < commands; i++) {
                String line = scanner.nextLine();
                String[] parts = line.split(" ");
                if (parts[0].equals("insertAt")) {
                    int index = Integer.parseInt(parts[1]);
                    int value = Integer.parseInt(parts[2]);
                    linkedList.insertAt(index, value);
                } else if (parts[0].equals("getAt")) {
                    int index = Integer.parseInt(parts[1]);
                    Integer result = linkedList.getAt(index);
                    sb.append(result + "\n");
                }
            }
            System.out.println(sb);
        }
    }

}
