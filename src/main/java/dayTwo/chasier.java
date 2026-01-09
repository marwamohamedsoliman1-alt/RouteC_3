package dayTwo;

import java.util.Scanner;

public class chasier {
    public   static void main() {
        double total=0;
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the numbers of items ");
        int quantity=sc.nextInt();
        for(int i=0;i<=quantity;i++)
        {
            System.out.println("enter the total of each item  ");
            double price =sc.nextDouble();
            total+=price;
        }
        System.out.println("the total price is "+total);

    }
}

