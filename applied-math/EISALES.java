import java.util.Scanner;

class EISALES {
    static long[] salesLevel = { 0, 20, 50, 200, 500, 2000, Long.MAX_VALUE };
    static double[] rewardRate = { 0, 0.02, 0.03, 0.04, 0.05, 0.06, 0.07 };

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long sales = sc.nextLong();
        sc.close();
        double reward = 0;
        for (int i = 0; i < salesLevel.length; i++) {
            if (sales >= salesLevel[i]) {
                reward += (Math.min(sales, salesLevel[i + 1]) - salesLevel[i]) * rewardRate[i + 1];
            }
        }
        System.out.print((double)Math.round(reward * 1000) / 1000);
    }
}
