package dayOne;

import java.util.Scanner;

public class Assignment {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter  num1: ");
        int num1 = scanner.nextInt();
        System.out.print("Enter  num2: ");
        int num2 = scanner.nextInt();
        scanner.close();
        System.out.println("the sum of two numbers is : " + (num1 + num2));
        System.out.println("the difference of two numbers is : " + (num1 - num2));
        System.out.println("the product of two numbers is : " + (num1 * num2));
        System.out.println("the remainder of two numbers is : " + (num1 % num2));
        if (num1 > num2) {
            System.out.println("num1 is greater than num2");
        } else if (num2 > num1) {
            System.out.println("num2 is greater than num1");

        } else {
            System.out.println("num2 is equal  num1");
        }
        if (num2 == num1) {
            System.out.println("the two numbers are equal");
        } else {
            System.out.println("the two numbers are not equal");
        }
        if (num1 > 0 && num2 > 0) {
            System.out.println("num1 and num2 are positive ");
        } else if (num1 > 0 || num2 > 0) {
            System.out.println("one of them is positive  ");

        } else {
            System.out.println("both are negative  ");
        }

            String x = (num1 > num2) ? "num1 is greater than num2" : (num2 > num1) ? "num2 is greater than num1" : "num1 is equal num2";
            System.out.println(x);
            String Type = (num1 % 2 == 0) ? "num1 is even" : "num2 is odd";
            System.out.println(Type);


        }
    }