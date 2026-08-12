import java.util.Scanner;

class EIUBIRTH {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int nTestCase = sc.nextInt();
        int[] arr = new int[nTestCase];
        for (int i = 0; i < arr.length; i++) {

            long blueGifts = sc.nextLong();
            long redGifts = sc.nextLong();
            long bluePrice = sc.nextLong();
            long redPrice = sc.nextLong();
            long exchangePrice = sc.nextLong();
            long payment = 0;

            if (bluePrice + exchangePrice < redPrice) {
                payment = blueGifts * bluePrice + redGifts * (bluePrice + exchangePrice) ;
            } else {
                if (redPrice + exchangePrice < bluePrice) {
                    payment = redGifts * redPrice + blueGifts * (redPrice + exchangePrice);
                } else {
                    payment = blueGifts * bluePrice + redGifts * redPrice;
                }
            }
            System.out.println(payment);
        }
        sc.close();
    }
}
