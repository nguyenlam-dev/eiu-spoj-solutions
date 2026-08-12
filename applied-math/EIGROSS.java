import java.util.Scanner;

class EIGROSS {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int numOfPeople = sc.nextInt();
        double[] aftertaxIncomeOfEachPeople = new double[numOfPeople];

        for (int i = 0; i < numOfPeople; i++) {
            aftertaxIncomeOfEachPeople[i] = sc.nextDouble();
        }
        for (int i = 0; i < numOfPeople; i++) {
            double taxFromCompany = 0;
            taxFromCompany = aftertaxIncomeOfEachPeople[i] / 0.9 * 0.1;
            System.out.printf("%.2f\n", taxFromCompany);
        }

        sc.close();
    }
}
