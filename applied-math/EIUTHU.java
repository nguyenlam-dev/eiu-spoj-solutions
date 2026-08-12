import java.util.ArrayList;
import java.util.Scanner;

class EIUTHU {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String firstPart = sc.nextLine();
        String secondPart = sc.nextLine();

        boolean isMatch = false;
        int duplicatedLocation = -1;

        int maxLength = Math.min(firstPart.length(), secondPart.length());

        // trunghoccosotran
        // trandainghia
        // standardLength = 12
        ArrayList<Integer> duplicatedLetter = new ArrayList<>();
        int count = 0;
        

        for (int i = secondPart.length() - 1; i >= 0; i--) {
            if (secondPart.charAt(i) != firstPart.charAt(0)) {
                isMatch = false;
                break;
            } else {
                isMatch = true;
            }
            if (isMatch == true) {
                duplicatedLetter.add(i);
                count += 1;
            }
        }
        boolean flag = false;
        // trandainghia - 12
        // trunghoccosotran - 16
        for (int k = duplicatedLetter.size() - 1; k >= 0; k--) {

            int checkMatchingLetter = 0;
            for (int i = duplicatedLetter.get(k); i < firstPart.length() - duplicatedLetter.get(k); i++) {

                if (firstPart.charAt(i) == secondPart.charAt(checkMatchingLetter)) {
                    flag = true;
                    checkMatchingLetter += 1;
                } else {
                    flag = false;
                    break;
                }
            }
            System.out.println(k);
            if (flag == true) {
                duplicatedLocation = duplicatedLetter.get(k);
                break;
            } else {
                duplicatedLocation = 0;
            }
        }
        System.out.println(duplicatedLocation);
        int shortestPossibleLength = 0;
        if (duplicatedLocation == 0){
            shortestPossibleLength = firstPart.length() + secondPart.length();
        } else {
            shortestPossibleLength = duplicatedLocation + secondPart.length();
        }
        
        System.out.println(shortestPossibleLength);
        System.out.println(maxLength + count);
        sc.close();
    }
}
