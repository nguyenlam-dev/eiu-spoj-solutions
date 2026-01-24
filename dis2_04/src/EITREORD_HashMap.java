import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
// Instead using findIndex(), I used Hashmap to find index of root O(1).
class EITREORD_HashMap {
   public static void main(String[] args) {
      int nVertices = reader.nextInt();
      int[] preOrder = readPreorder(nVertices);
      Map<Integer, Integer> inorderMap = readInorder(nVertices);

      Node root = buildTree(preOrder, inorderMap, 0, preOrder.length - 1);
      appendPostOrder(root);
      System.out.println(sb);
   }

   static int[] readPreorder(int nVertices) {
      int[] graph = new int[nVertices];
      for (int i = 0; i < nVertices; i++) {
         graph[i] = reader.nextInt();
      }
      return graph;
   }

   static Map<Integer, Integer> readInorder(int nVertices) {
      Map<Integer, Integer> inorderMap = new HashMap<>();
      for (int i = 0; i < nVertices; i++) {
         inorderMap.put(reader.nextInt(), i);
      }
      return inorderMap;
   }

   static int findIndex(int[] inorder, int start, int end, int rootVal) {
      for (int i = start; i <= end; i++) {
         if (inorder[i] == rootVal) {
            return i;
         }
      }
      return -1;
   }

   static int currentIndex = 0;
   static Node buildTree(int[] preorder, Map<Integer, Integer> inorderMap, int start, int end) {
       if (start > end) {
         return null;
       }

       int rootVal = preorder[currentIndex++];
       Node root = new Node(rootVal);

       int rootIndex = inorderMap.get(rootVal);

       root.left = buildTree(preorder, inorderMap, start, rootIndex - 1);
       root.right = buildTree(preorder, inorderMap, rootIndex + 1, end);

       return root;
   }

   static void appendPostOrder(Node node) {
      if (node == null) {
         return;
      }
      appendPostOrder(node.left);
      appendPostOrder(node.right);
      sb.append(node.id).append(" ");
   }

   static class Node {
      int id;
      Node left = null;
      Node right = null;

      public Node(int id) {
         this.id = id;
      }
   }

   // Don't see below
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
