import java.util.Scanner;

class EIUTRAN1 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String Aztecs = sc.nextLine();
        String Mayans = sc.nextLine();
        boolean flag = true;

        // Check.
        for (int i = 0; i < Aztecs.length(); i++) {
            if (Aztecs.charAt(i) != Mayans.charAt((Mayans.length() - 1) - i)) {
                flag = false;
                break;
            }
        }

        if (flag) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }

        sc.close();
    }
}