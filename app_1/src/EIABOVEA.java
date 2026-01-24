import java.util.Scanner;

class EIABOVEA {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int quantity = sc.nextInt();
        int[] numbers = new int[quantity];
        long total = 0;

        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = sc.nextInt();
            total += numbers[i];
        }

        double average = total / quantity;
        int count = 0;

        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] > average){
                count += 1;
            }
        }
        System.out.println(count);
        sc.close();
    }
}
