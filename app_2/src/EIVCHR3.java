import java.util.Arrays;
import java.util.Scanner;

class EIVCHR3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int itemQuantity = sc.nextInt();
        int voucherQuantity = sc.nextInt();

        int payment = 0;
        long totalPricesHaveVoucher = 0;
        long totalPaymentAfterDiscount = 0;
        long totalPayment = 0;

        int[] itemPrice = new int[itemQuantity];

        // Case vouchers over items
        if (voucherQuantity > itemQuantity) {
            voucherQuantity = itemQuantity;
        }

        // Input prices of all item and adding all prices of items.
        for (int order = 0; order < itemQuantity; order++) {
            itemPrice[order] = sc.nextInt();
            totalPayment += itemPrice[order];
        }

        /*
         * Sort of prices of all item and applying vouncher quantity for the highest
         * prices.
         */
        Arrays.sort(itemPrice);

        for (int times = 1; times <= voucherQuantity; times++) {
            int discountMoney = (int) (itemPrice[itemQuantity - times] * 0.3);

            totalPricesHaveVoucher += itemPrice[itemQuantity - times];

            if (discountMoney <= 50_000) {
                payment = itemPrice[itemQuantity - times] - discountMoney;
            } else {
                payment = itemPrice[itemQuantity - times] - 50_000;
            }
            totalPaymentAfterDiscount += payment;
        }

        // Calculating the amount of money Hoa need to spend on items.

        totalPayment = totalPayment - totalPricesHaveVoucher + totalPaymentAfterDiscount;
        System.out.println(totalPayment);
        sc.close();

    }
}
