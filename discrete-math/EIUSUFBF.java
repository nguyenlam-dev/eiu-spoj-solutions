import java.util.*;
import java.io.*;

class EIUSUFBF {
   public static void main(String[] args) throws IOException {
      int nStudents = reader.nextInt();
      int nConnections = reader.nextInt();
      int minFriends = reader.nextInt();

      Student[] graph = new Student[nStudents];

      for (int i = 0; i < graph.length; i++) {
         graph[i] = new Student(i);
      }

      for (int i = 0; i < nConnections; i++) {
         Student u = new Student(reader.nextInt());
         Student v = new Student(reader.nextInt());
         u.beFriend(v);
      }

      for (Student student : graph) {
         sb.append(student.id).append(" ");
         student.sortFriendList();
         for (Student friend : student.friendList) {
            if (friend.isLessFriend(minFriends)) {
               sb.append(friend.id).append(" ");
            }
         }
         sb.append("\n");
      }

      System.out.print(sb);
   }

   static class Student {
      int id;
      List<Student> friendList = new ArrayList<>();

      public Student(int id) {
         this.id = id;
      }

      public void beFriend(Student student) {
         friendList.add(student);
         student.friendList.add(this);
      }

      void sortFriendList() {
         friendList.sort((a1, a2) -> a1.id - a2.id);
      }

      public boolean isLessFriend(int minFriends) {
         return friendList.size() < minFriends;
      }
   }

   /*
    * Don't see below
    */

   static Reader reader = new Reader();
   static StringBuilder sb = new StringBuilder();
   static Random rd = new Random();

   static class Reader {
      private int BUFFER_SIZE = 1 << 16;
      private byte[] buffer = new byte[BUFFER_SIZE];
      private int bufferPointer = 0, bytesRead = 0;
      private InputStream rd;

      public Reader() {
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
