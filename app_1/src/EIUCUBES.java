import java.util.Scanner;

class EIUCUBES {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double totalBricks = sc.nextDouble();
        int layerNum = (int) Math.cbrt(6 * totalBricks);
        double totalBricksOfPyramid = (layerNum * (layerNum + 1) * (layerNum + 2)) / 6;

        if (totalBricksOfPyramid > totalBricks) {
            layerNum -= 1;
        }
       
        System.out.println(layerNum);

        sc.close();
    }
}