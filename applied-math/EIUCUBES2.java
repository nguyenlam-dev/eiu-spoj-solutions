import java.util.Scanner;

class EIUCUBES2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuilder sb = new StringBuilder();

        int brickTypes = sc.nextInt();
        long layerNum = 0;

        for (int i = 0; i < brickTypes; i++) {
            long totalBricks = sc.nextLong();
            layerNum = (long) Math.cbrt(6 * totalBricks);
            long brickNumOfStandardPyramid = (layerNum * (layerNum + 1) * (layerNum + 2)) / 6;

            if (brickNumOfStandardPyramid <= totalBricks) {
                sb.append(layerNum).append(" ");
            } else {
                sb.append(layerNum - 1).append(" ");
            }
        }

        System.out.println(sb);
        sc.close();
    }
}
