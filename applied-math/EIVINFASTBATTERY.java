import java.util.Scanner;

class EIVINFASTBATTERY {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        long batteryCost = sc.nextLong();
        long valueUsedBattery = sc.nextLong();
        int months = sc.nextInt();
        double interestRate = sc.nextDouble() / 100;
        
        double mValueAfterTMonths = valueUsedBattery / Math.pow(1 + interestRate, months);
        double netBatteryCost = batteryCost - mValueAfterTMonths;
        // Annuity Factor là một hệ số được sử dụng để tính toán giá trị hiện tại hoặc giá trị tương lai của một chuỗi các thanh toán đều đặn.
        double annuityFactor = (1 - Math.pow(1 + interestRate, -months)) / interestRate;
        
        double profitsEachMonth = netBatteryCost / annuityFactor;
        
        System.out.println((long) Math.round(profitsEachMonth));
       
    }
}
