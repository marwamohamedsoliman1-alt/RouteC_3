package dayTwo;

import java.util.Scanner;

public class assignment2 {
    static void main() {


        //print correct password
    int correctPass=123456;
     Scanner sc=new Scanner(System.in);
            System.out.println("enter password");
            int enteredPass=sc.nextInt();
            while (correctPass!=enteredPass) {
                System.out.println("password is wrong please enter correct  password");
                enteredPass=sc.nextInt();
            }
            if(enteredPass==correctPass) {
                System.out.println("Password  is Correct");
            }

    }



    }

