import java.util.Arrays;
import java.util.Scanner;

// https://oj.eiu.edu.vn/problem/eijump
public class EIJUMP {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] color = new int[n];
        for (int i = 0; i < n; i++) {
            color[i] = sc.nextInt();
        }

        sc.close();

        int[] lastSeenIndex = new int[200001];
        Arrays.fill(lastSeenIndex, -1);

        int[] nextSameColor = new int[n];

        // Idea: At index i, what is the next index of the same color rock.
        // If index not found, then -1. Else the next same color of color at i is lastSeenIndex[color at i].
        for (int i = n - 1; i >= 0; i--) {
            nextSameColor[i] = lastSeenIndex[color[i]];
            lastSeenIndex[color[i]] = i;
        }

        int[] minJumps = new int[n];
        Arrays.fill(minJumps, n);
        minJumps[0] = 0;

        for (int i = 0; i < n - 1; i++) {
            int stepFromHere = minJumps[i] + 1;

            // Notify the next color.
            if(stepFromHere < minJumps[i + 1]) {
                minJumps[i + 1] = stepFromHere;
            }

            // Notify the next same color.
            int target = nextSameColor[i];
            if (target != - 1 && stepFromHere < minJumps[target]) {
                minJumps[target] = stepFromHere;
            }
        }

        System.out.print(minJumps[n - 1]);
    }
}
