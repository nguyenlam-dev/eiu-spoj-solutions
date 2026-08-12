import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

public class EIUCRDT {
   static InputReader reader = new InputReader(System.in);
   static StringBuilder sb = new StringBuilder();

   public static void main(String[] args) {
      int numberOfCourses = reader.nextInt();

      ScoreBoard scoreBoard = new ScoreBoard();
      addSubjects(scoreBoard, numberOfCourses);
      addScores(scoreBoard, numberOfCourses);

      System.out.print(scoreBoard.getTotalGainedCredit());
   }

   static void addSubjects(ScoreBoard scoreBoard, int numberOfCourses) {
      for (int i = 0; i < numberOfCourses; i++) {
         String code = reader.next();
         int numberOfCredits = reader.nextInt();
         Subject subject = new Subject(numberOfCredits);
         scoreBoard.addSubjectByCode(code, subject);
      }
   }

   static void addScores(ScoreBoard scoreBoard, int numberOfCourses) {
      for (int i = 0; i < numberOfCourses; i++) {
         int score = reader.nextInt();
         String code = reader.next();
         scoreBoard.addScore(score, code);
      }
   }

   static class ScoreBoard {
      Map<String, Subject> subjectsByCode = new HashMap<>();

      public void addSubjectByCode(String code, Subject subject) {
         subjectsByCode.putIfAbsent(code, subject);
      }

      public void addScore(int score, String code) {
         Subject subject = subjectsByCode.get(code);
         subject.setScore(score);
      }

      public int getTotalGainedCredit() {
         int totalGainedCredit = 0;
         for (Subject subject : subjectsByCode.values()) {
            if (subject.getScore() >= 50) {
               totalGainedCredit += subject.getNumberOfCredits();
            }
         }
         return totalGainedCredit;
      }

      public Map<String, Subject> getSubjectsByCode() {
         return subjectsByCode;
      }

      public void printSubjects() {
         for (String code : subjectsByCode.keySet()) {
            Subject subject = subjectsByCode.get(code);
            System.out.println(code + " " + subject.toString());
         }
      }

   }

   static class Subject {
      private int numberOfCredits;
      private int score;

      public Subject(int numberOfCredits) {
         this.numberOfCredits = numberOfCredits;
      }

      public void setScore(int score) {
         this.score = score;
      }

      public int getNumberOfCredits() {
         return numberOfCredits;
      }

      public int getScore() {
         return score;
      }

      @Override
      public String toString() {
         return numberOfCredits + " " + score;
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
