import java.util.Scanner;

class EIVCHR2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int itemQuantity = sc.nextInt();
        int priceHasVoucher = 0;
        int discountMoney = 0;
        int payment = 0;
        int[] itemPrice = new int[itemQuantity];

        long totalPayment = 0;

        // Select the highest price.
        for (int order = 0; order < itemQuantity; order++) {
            itemPrice[order] = sc.nextInt();
            if (itemPrice[order] > priceHasVoucher) {
                priceHasVoucher = itemPrice[order];
            }
            totalPayment += itemPrice[order];
        }
        // Calculating discount money of the highest price.
        discountMoney = (int) (priceHasVoucher * 0.3);

        if (discountMoney <= 50_000) {
            payment = priceHasVoucher - discountMoney;
        } else {
            payment = priceHasVoucher - 50_000;
        }

        // Calculating the amount of money Hoa need to spend on items.
        totalPayment = totalPayment - priceHasVoucher + payment;
        System.out.println(totalPayment);
        sc.close();
    }

}
