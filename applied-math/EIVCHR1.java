import java.util.Scanner;

class EIVCHR1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long initialMoney = sc.nextLong();
        long discountMoney = (long) (initialMoney * 0.3);
        long payment = 0;
        if (discountMoney <= 50_000){
            payment = initialMoney - discountMoney;
        } else {
            payment = initialMoney - 50_000;
        }
        System.out.println(payment);
        sc.close();
    }
    
}