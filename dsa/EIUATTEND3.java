import java.io.*;
import java.util.*;

public class EIUATTEND3 {
   static InputReader reader = new InputReader(System.in);
   static StringBuilder resultBuilder = new StringBuilder();

   public static void main(String[] args) {
      int classSizes = reader.nextInt();
      int attendances = reader.nextInt();

      Map<String, StudentClass> studentClasses = new TreeMap<>();
      registerStudents(classSizes, studentClasses);
      checkingAttendances(attendances, studentClasses);
      printAttendances(studentClasses);

      System.out.println(resultBuilder);
   }

   static void registerStudents(int classSizes, Map<String, StudentClass> studentClasses) {
      for (int i = 0; i < classSizes; i++) {
         String studentID = reader.next();
         String classID = reader.next();

         StudentClass studentClass = studentClasses.computeIfAbsent(classID, create -> new StudentClass());
         studentClass.addStudent(studentID);
      }
   }

   static void checkingAttendances(int attendances, Map<String, StudentClass> studentClasses) {
      // Map< classID, Map< timestamp, Set<studentID> > >
      Map<String, Map<Long, Set<String>>> attendanceMap = new HashMap<>();

      for (int i = 0; i < attendances; i++) {
         long time = reader.nextLong();
         String studentID = reader.next();
         String classID = reader.next();
         int check = reader.nextInt();

         Map<Long, Set<String>> timeMap = attendanceMap.computeIfAbsent(classID, k -> new HashMap<>());
         Set<String> students = timeMap.computeIfAbsent(time, t -> new HashSet<>());
         students.add(studentID);

         StudentClass studentClass = studentClasses.get(classID);
         if (studentClass == null)
            continue;

         Student student = studentClass.getStudent(studentID);
         if (student == null)
            continue;

         student.checking(check);
      }

      // Xử lý những học sinh không được điểm danh coi là nghỉ
      for (String classID : attendanceMap.keySet()) {
         StudentClass studentClass = studentClasses.get(classID);
         if (studentClass == null)
            continue;

         for (Map.Entry<Long, Set<String>> session : attendanceMap.get(classID).entrySet()) {
            Set<String> checkedStudents = session.getValue();
            for (String studentID : studentClass.studentsByID.keySet()) {
               if (!checkedStudents.contains(studentID)) {
                  studentClass.getStudent(studentID).checking(0);
               }
            }
         }

      }
   }

   static void printAttendances(Map<String, StudentClass> studentClasses) {
      for (Map.Entry<String, StudentClass> entry : studentClasses.entrySet()) {
         resultBuilder.append(entry.getKey()).append("\n").append(entry.getValue().toString());
      }
   }

   static class StudentClass {
      private Map<String, Student> studentsByID = new TreeMap<>();

      public void addStudent(String studentID) {
         Student student = new Student();
         studentsByID.put(studentID, student);
      }

      public Student getStudent(String studentID) {
         return studentsByID.get(studentID);
      }

      @Override
      public String toString() {
         String string = "";
         for (Map.Entry<String, Student> entry : studentsByID.entrySet()) {
            string += entry.getKey() + " " + entry.getValue().toString() + "\n";
         }
         return string;
      }
   }

   static class Student {
      private int numberOfAbsences = 0;
      private int numberOfAttendances = 0;

      public void checking(int check) {
         if (check == 1) {
            numberOfAttendances += 1;
         } else {
            numberOfAbsences += 1;
         }
      }

      @Override
      public String toString() {
         return numberOfAbsences + " " + numberOfAttendances;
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

      public float nextFloat() {
         return Float.parseFloat(next());
      }

   }
}
