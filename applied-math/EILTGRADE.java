import java.util.Scanner;

class EILTGRADE {
    static int[] scores = { 50, 52, 53, 55, 60, 65, 70, 75, 80, 85, 90, 100 };
    static String[] letterGrades = { "F", "D-", "D", "D+", "C-", "C", "C+", "B-", "B", "B+", "A-", "A" };
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int score = sc.nextInt();
        System.out.print(checkScore(score));
    }
    static String checkScore (int score) {
        String letterGrade = null;
        for (int i = 0; i < scores.length; i++) {
            if (score < scores[i]) {
                letterGrade = letterGrades[i];
                break;
            }
        }
        return letterGrade;
    }
}
