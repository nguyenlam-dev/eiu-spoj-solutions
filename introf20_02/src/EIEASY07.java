import java.util.Scanner;

class EIEASY07 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int amountConsumption = sc.nextInt();
        long payment = 0;
        int i = 0;
        int[] consumingLevel = new int[] { 100, 1000, 2000, 5000, 10000 };
        int[] priceLevel = new int[] { 200, 500, 1000, 10000, 12000 };

        while (amountConsumption > 0 && i < consumingLevel.length) {
            int consumption = Math.min(amountConsumption, consumingLevel[i]);
            payment += consumption * priceLevel[i];
            amountConsumption -= consumption;
            i++;
        }
        payment += (long) amountConsumption * 100000;

        System.out.println(payment);
        sc.close();
    }
}
