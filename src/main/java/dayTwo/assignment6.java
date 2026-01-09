package dayTwo;

import java.util.Scanner;

public class assignment6 {
    static void main() {
        //Write a program to print the Fibonacci series up to n terms using loops.

        int first=0;
        int second=1;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number " );
        int number=sc.nextInt();
        for(int i=0;i<number;i++){
            System.out.println(first);
            int next=first+second;
            first=second;
            second=next;
        }
    }
}
