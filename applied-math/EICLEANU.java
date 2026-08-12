import java.util.Scanner;

class EICLEANU {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int thrownToyNumber = sc.nextInt();
        long sumSteps = 0;
        for (int i = 0; i < thrownToyNumber; i++) {
            int steps = sc.nextInt();
            sumSteps += steps * 2;
        }
        System.out.println(sumSteps);
        sc.close();
    }
}
