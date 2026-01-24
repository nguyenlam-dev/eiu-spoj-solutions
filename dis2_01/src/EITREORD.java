import java.io.*;
import java.util.*;

public class EITREORD {
   public static void main(String[] args) {
      int numberOfNodes = reader.nextInt();
      Node[] nodes = readTree(numberOfNodes);
      Node[] preorder = readOrder(nodes);
      Node[] inorder = readOrder(nodes);


   }

   static void findTree(Node[] preorder, Node[] inorder, Node[] nodes) {

   }

   static void appendPostOrder(Node node) {
      if (node.hasLeft()) {
         appendPostOrder(node.left);
      }
      if (node.hasRight()) {
         appendPostOrder(node.right);
      }
      sb.append(node.id).append(" ");
   }

   static Node[] readTree(int nNode) {
      Node[] nodes = new Node[nNode];
      for (var i = 0; i < nNode; i++) {
         nodes[i] = new Node(i);
      }
      return nodes;
   }

   static Node[] readOrder(Node[] nodes) {
      Node[] order = new Node[nodes.length];
      for (int i = 0; i < nodes.length; i++) {
         int id = reader.nextInt();
         order[i] = nodes[id];
      }
      return order;
   }

   static class Node {
      public int id;
      public Node left;
      public Node right;

      public Node(int id) {
         this.id = id;
      }

      public boolean hasLeft() {
         if (left != null) {
            return true;
         }
         return false;
      }

      public boolean hasRight() {
         if (right != null) {
            return true;
         }
         return false;
      }
   }

   static InputReader reader = new InputReader();
   static StringBuilder sb = new StringBuilder();
   static Random rd = new Random();

   static class InputReader {
      private int BUFFER_SIZE = 1 << 16;
      private byte[] buffer = new byte[BUFFER_SIZE];
      private int bufferPointer = 0, bytesRead = 0;
      private InputStream rd;

      public InputReader() {
         this.rd = System.in;
      }

      private byte read() {
         if (bufferPointer == bytesRead) {
            bufferPointer = 0;
            try {
               bytesRead = rd.read(buffer, bufferPointer, BUFFER_SIZE);
            } catch (IOException e) {
               e.printStackTrace();
            }
            if (bytesRead == -1) {
               return -1;
            }
         }
         return buffer[bufferPointer++];
      }

      public boolean hasNext() {
         int c = read();
         while (c <= ' ' && c != -1) {
            c = read();
         }
         if (c == -1) {
            return false;
         }
         bufferPointer--;
         return true;
      }

      public int nextInt() {
         int number = 0;
         int c = read();
         while (c <= ' ') {
            c = read();
         }
         boolean negative = (c == '-');
         if (negative) {
            c = read();
         }
         do {
            number = number * 10 + (c - '0');
            c = read();
         } while (c >= '0' && c <= '9');
         return negative ? -number : number;
      }

      public long nextLong() {
         long number = 0L;
         int c = read();
         while (c <= ' ') {
            c = read();
         }
         boolean negative = (c == '-');
         if (negative) {
            c = read();
         }
         do {
            number = number * 10 + (c - '0');
            c = read();
         } while (c >= '0' && c <= '9');
         return negative ? -number : number;
      }

      public String next() {
         int c = read();
         while (c <= ' ') {
            c = read();
         }
         StringBuilder t = new StringBuilder();
         do {
            t.append((char) c);
            c = read();
         } while (c > ' ');
         return t.toString();
      }

      public String nextLine() {
         int c = read();
         while (c == '\n' || c == '\r') {
            c = read();
         }
         StringBuilder t = new StringBuilder();
         while (c != '\n' && c != '\r' && c != -1) {
            t.append((char) c);
            c = read();
         }
         return t.toString();
      }

      public double nextDouble() {
         return Double.parseDouble(next());
      }

      public char nextChar() {
         int c = read();
         while (c <= ' ') {
            c = read();
         }
         return (char) c;
      }
   }
}
