package dayTwo;

import javax.swing.*;
import java.util.Scanner;

public class assignment7 {
    static void main() {
        //11. Write a program to check whether a number is a palindrome or not using loops.
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter number : ");
        int number1 = sc.nextInt();
        int revrse=0;
        int number2=number1;
        while(number2!=0){
            revrse=revrse*10+number2%10;
              number2=number2/10;
        }
        System.out.println(revrse);
        if (revrse==number1){
            System.out.println("The two number are palindrome  " );
        }
        else {
            System.out.println("The two number are not palindrome  ");
        }


    }
}
