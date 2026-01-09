package dayTwo;

import java.util.Scanner;

public class assignment {
    static void main() {
        Scanner sc = new Scanner(System.in);
//        System.out.print("Enter number: ");
//        int number = sc.nextInt();
//        int reverse = 0;
//        while (number != 0) {
//            int digit = number % 10;
//            reverse = reverse * 10 + digit;
//            number = number / 10;
//        }
//        System.out.println(reverse);
// count how many digits
//        System.out.print("Enter number you want to count  ");
//        int number2 = sc.nextInt();
//        int cont = 0;
//        if (number2 == 0) {
//            System.out.println("count of digits is 1");
//        } else {
//            while (number2 != 0) {
//                cont++;
//                number2 = number2 / 10;
//
//            }
//
//            System.out.println("count of digits is " + cont);
//        }
        // sum of digits
        System.out.print("Enter number you want to calculate  the of digits   ");
        int number3 = sc.nextInt();
        int count = 0;
        if (number3 == 0) {
            System.out.println("the sum of digits is 0" + count);
        } else {
            while (number3 != 0) {

                int digit = number3 % 10;
                 count = digit + count;
                number3 = number3 / 10;

            }

        }
        System.out.print("The sum of digits are  " + count);
    }
}