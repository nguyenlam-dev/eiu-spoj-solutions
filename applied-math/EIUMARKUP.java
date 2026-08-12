import java.util.Scanner;

class EIUMARKUP {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int productQuantity = sc.nextInt();
        int costs = 200;
        int payment = 0;

        for (int number = 0; number < productQuantity; number++) {
            if (number % 100 == 0 && number > 0) {
                costs--;
            }
            costs = Math.max(costs, 180);
            payment += costs;
        }
        System.out.println(payment);
        sc.close();
    }

}
