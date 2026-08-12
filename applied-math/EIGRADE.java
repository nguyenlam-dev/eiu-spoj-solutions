import java.util.Scanner;

public class EIGRADE {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        short studentNumber = sc.nextShort();
        byte scoreColumn = sc.nextByte();

        for (int studentOrder = 0; studentOrder < studentNumber; studentOrder++) {
            int[] scores = new int[scoreColumn];
            int avgGrade = getAvgGrade(scores);
            System.out.println(avgGrade);
            for (int i = 0; i < grades.length; i++) {
                if (avgGrade >= grades[i]) {
                    System.out.println(gradeLetters[i]);
                    break;
                }
            }
        }

        sc.close();
    }

    static int[] grades = new int[] { 90, 85, 80, 75, 70, 65, 60, 55, 53, 52, 50, 0 };
    static String[] gradeLetters = new String[] { "A", "-A", "B+", "B", "B-", "C+", "C", "C-", "D+", "D", "D-", "F" };

    static int getAvgGrade(int[] scores) {
        int sum = 0;
        for (int i = 0; i < scores.length; i++) {
            scores[i] = sc.nextInt();
            sum += scores[i];
        }
        return (int) (sum / scores.length);
    }
}
