package dayTwo;

import java.util.Scanner;

public class assignment4 {
    static void main() {
        int fact = 1;

        Scanner sc = new Scanner(System.in);
        System.out.println("enter number that you want to calculate the factiorial ");

        int number = sc.nextInt();
        while (number <= 0) {
            System.out.println("Please enter positive number  ");
            number = sc.nextInt();
        }
        while (number > 0) {
            for (int i = 1; i <= number; i++) {
                fact = fact * i;


            }
            System.out.println(fact);
            System.out.println("enter number that you want to calculate the factiorial ");
            number = sc.nextInt();
            fact = 1;
        }
    }


}
