import java.util.Scanner;

class EIFREEZER{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int L = sc.nextInt();
        sc.close();
        int[] dimensions = findBestDimensions(L);
        System.out.println(dimensions[2] + " " + dimensions[1] + " " + dimensions[0]);
    }

    public static int[] findBestDimensions(int L) {
        int minSurfaceArea = Integer.MAX_VALUE;
        int[] bestDims = new int[3];

        for (int a = 1; a <= Math.cbrt(L); a++) {
            if (L % a == 0) {
                for (int b = a; b <= Math.sqrt(L / a); b++) {
                    if ((L / a) % b == 0) {
                        int c = L / (a * b);
                        int surfaceArea = 2 * (a * b + b * c + c * a);
                        if (surfaceArea < minSurfaceArea) {
                            minSurfaceArea = surfaceArea;
                            bestDims[0] = a;
                            bestDims[1] = b;
                            bestDims[2] = c;
                        } else if (surfaceArea == minSurfaceArea) {
                            int[] newDims = {a, b, c};
                            if (isLexicographicallyLarger(newDims, bestDims)) {
                                bestDims[0] = a;
                                bestDims[1] = b;
                                bestDims[2] = c;
                            }
                        }
                    }
                }
            }
        }
        java.util.Arrays.sort(bestDims);
        return bestDims;
    }

    private static boolean isLexicographicallyLarger(int[] newDims, int[] bestDims) {
        for (int i = 0; i < 3; i++) {
            if (newDims[i] > bestDims[i]) {
                return true;
            } else if (newDims[i] < bestDims[i]) {
                return false;
            }
        }
        return false;
    }
}