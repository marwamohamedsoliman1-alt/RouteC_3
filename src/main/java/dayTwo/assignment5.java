package dayTwo;

import java.util.Scanner;

public class assignment5
{
    static void main() {


        //Keep reading numbers from the user and stop when the user enters 0, then print the sum of all
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number : ");
        int number = sc.nextInt();
        int sum=0;
        while (number != 0) {
            sum = sum + number;
            System.out.print("Enter number : ");
            number = sc.nextInt();

        }
        if (number == 0) {
            System.out.println("the sum is " + sum);


        }
    }}




