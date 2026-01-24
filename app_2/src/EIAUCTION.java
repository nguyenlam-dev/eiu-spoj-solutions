import java.util.Scanner;

class EIAUCTION {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        short groupSize = sc.nextShort();
        int outcomeRoll[] = new int[groupSize];

        for (int order = 0; order < groupSize; order++) {
            outcomeRoll[order] = sc.nextInt();
        }

        int position = 0;
        int uniqueHighestOutcome = 6;

        for (int timeRelapse = 0; timeRelapse < 6; timeRelapse++) {
            int count = 0;

            for (int check = groupSize - 1; check >= 0; check--) {
                if (uniqueHighestOutcome == outcomeRoll[check]) {
                    position = check + 1;
                    count += 1;
                }
            }

            if (count == groupSize && uniqueHighestOutcome != 1) {
                uniqueHighestOutcome = 0;
                break;
            } else {
                if (count == 0 || count > 1 && count < groupSize - 1) {
                    uniqueHighestOutcome -= 1;
                } else {
                    break;
                }

            }
        }

        if (uniqueHighestOutcome == 0) {
            System.out.println("none");
        } else {
            System.out.println(position);
        }

        sc.close();
    }
}
