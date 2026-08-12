import java.util.Scanner;

class EIWORKER_notDoneYet {
    static int m = 1_000_000;
    static long[] taxLevels = { 0, 9 * m, 14 * m, 19 * m, 27 * m, 41 * m, 61 * m, 89 * m, Long.MAX_VALUE };
    static double[] taxRates = { 0, 0.05, 0.1, 0.15, 0.2, 0.25, 0.3, 0.35 };
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int workers = sc.nextInt();
        int k = sc.nextInt();
        int salaryPerGood = sc.nextInt();
        String[] nameWorkers = new String[workers];
        int[] totalGoods = new int[workers];
        int[] exceptMoney = new int[workers];
        for (int i = 0; i < workers; i++) {
            nameWorkers[i] = sc.nextLine();
            totalGoods[i] = sc.nextInt();
            exceptMoney[i] = sc.nextInt();
            sc.nextLine();
        }
        long grossSalaries[] = calculateGrossSalary(workers, totalGoods, salaryPerGood);
        long remainSalaries[] = calculateRemainSalaries(workers, exceptMoney, grossSalaries);
        double netSalaries[] = calculateNetSalaries(workers, remainSalaries);
        for (int i = netSalaries.length - 1; i >= 0; i--) {
            System.out.println(netSalaries[i]);
            System.out.println(k);
        }
    }

    static long[] calculateGrossSalary(int workers, int[] totalGoods, int salaryPerGood) {
        long[] grossSalaries = new long[workers];
        for (int i = 0; i < grossSalaries.length; i++) {
            grossSalaries[i] = totalGoods[i] * salaryPerGood;
        }
        return grossSalaries;
    }

    static long[] calculateRemainSalaries(int workers, int[] exceptMoney, long[] grossSalaries) {
        long[] remainSalaries = new long[workers];
        for (int i = 0; i < remainSalaries.length; i++) {
            remainSalaries[i] = grossSalaries[i] - exceptMoney[i];
        }
        return remainSalaries;
    }

    static double[] calculateNetSalaries(int workers, long[] remainSalaries) {
        double[] netSalaries = new double[workers];
        for (int i = 0; i < remainSalaries.length; i++) {
            double taxPay = 0;
            for (int j = 0; j < taxLevels.length; j++) {
                if (remainSalaries[i] > taxLevels[i]) {
                    taxPay += (Math.min(remainSalaries[i], taxLevels[j + 1]) - taxLevels[j]) * taxRates[j];
                }
            }
            netSalaries[i] = remainSalaries[i] - taxPay;
        }
        return netSalaries;
    }
}
