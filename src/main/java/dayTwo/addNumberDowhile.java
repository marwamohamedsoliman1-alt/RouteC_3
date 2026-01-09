package dayTwo;

import java.util.Scanner;

public class addNumberDowhile
{
	public static void main(String[] args)
	{
        Scanner sc = new Scanner(System.in);

        boolean again ;
        do {
            System.out.print("Enter first number: ");
            double firstNumber = sc.nextDouble();
            System.out.print("Enter second number: ");
            double secondNumber = sc.nextDouble();
            double sum = firstNumber + secondNumber;
            System.out.println("do you want to do another operation? \n write true if you want \n if not write false ");
            again = sc.nextBoolean();
            if(again==false){
                System.out.println("good bye");
            }
        }
        while (again);
    }
}
