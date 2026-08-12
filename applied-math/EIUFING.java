import java.util.Scanner;

class EIUFING {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        long n = sc.nextLong();
        n = n % 18;
        String[] y = new String[] {"cai", "tro", "giua", "ap ut", "ut"};
        String[] z = new String[] {"trai", "phai"};

        if (n == 1) {
            System.out.printf("Ngon %s cua ban tay %s", y[0], z[0]);
        } else {
            if (n == 2){
                System.out.printf("Ngon %s cua ban tay %s", y[1], z[0]);
            } else{
                if (n == 3 || n == 17){
                    System.out.printf("Ngon %s cua ban tay %s", y[2], z[0]);
                } else{
                    if (n == 4 || n == 16){
                        System.out.printf("Ngon %s cua ban tay %s", y[3], z[0]);
                    } else {
                        if (n == 5 || n == 15){
                            System.out.printf("Ngon %s cua ban tay %s", y[4], z[0]);
                        } else {
                            if (n == 6 || n == 14){
                                System.out.printf("Ngon %s cua ban tay %s", y[4], z[1]);
                            } else {
                                if (n == 7 || n == 13){
                                    System.out.printf("Ngon %s cua ban tay %s", y[3], z[1]);
                                } else {
                                    if (n == 8 || n == 12){
                                        System.out.printf("Ngon %s cua ban tay %s", y[2], z[1]);
                                    } else {
                                        if (n == 9 || n == 11){
                                            System.out.printf("Ngon %s cua ban tay %s", y[1], z[1]);
                                        } else {
                                            if (n == 10 || n == 0){
                                                System.out.printf("Ngon %s cua ban tay %s", y[0], z[1]);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
       sc.close();
    }
    
}