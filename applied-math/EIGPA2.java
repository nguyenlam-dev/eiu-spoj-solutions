import java.util.Scanner;

class EIGPA2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numOfCourses = sc.nextInt();
        int temp = numOfCourses;
        double totalCourseGrade = 0;
        for (int i = 0; i < numOfCourses; i++) {
            double grade = sc.nextDouble();
            if (grade >= 50){
                totalCourseGrade += grade;
            } else {
                temp -= 1;
            }
        }

        double GPA = totalCourseGrade / temp;
        System.out.println(Math.round(GPA));
        sc.close();
    }
}
