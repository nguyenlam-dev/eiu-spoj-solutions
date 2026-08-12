import java.util.Scanner;

class EIUMONE {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int b = sc.nextInt();

        // Instead using if-else.     
        // Data driven programming.
        
        int[] denoms = new int[] {20, 10, 5, 1};

        for (int i = 0; i < 4; i++){
            if (b >= denoms[i]){
                System.out.println(denoms[i] + " " + (b / denoms[i]));
                b = b % denoms[i];
            }
        }

        sc.close();
    }
}
