import java.util.Scanner;

class EIUSTAT {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int totalStudent = sc.nextInt();
        sc.nextLine();

        String[] studentName = new String[totalStudent];
        int[] studentScore = new int[totalStudent];

        for (int i = 0; i < totalStudent; i++) {
            String inputLine = sc.nextLine();
            String[] parts = inputLine.split(" ");
            studentName[i] = parts[0]; 
            studentScore[i] = Integer.parseInt(parts[1]);
        }

        completedSubjectStudents(studentName, studentScore);
        sc.close();
    }

    static void completedSubjectStudents(String[] name, int[] score) {
        StringBuilder sb = new StringBuilder();
        int completing = 0;
        int uncompleting = 0;

        for (int i = 0; i < score.length; i++) {
            if (score[i] >= 50) {
                sb.append(name[i]).append("\n");
                completing += 1;
            } else {
                uncompleting += 1;
            }
        }

        System.out.print(sb.toString());
        System.out.printf("%d %d", completing, uncompleting); 
    }
}