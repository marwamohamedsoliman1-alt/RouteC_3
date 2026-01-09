package dayTwo;

import java.util.Scanner;

public class assignment3 {
    public static void main(String[] args) {
        //asking user to enter number until number id divisble by 5
        Scanner sc=new Scanner(System.in);
        System.out.println("enter number");
        int number=sc.nextInt();
        while(number%5!=0){
            System.out.println("enter another number");
            number=sc.nextInt();

        }
        if(number%5==0){
            System.out.println("number is divible by 5");
        }
        // driven menu
        int choice;
do {
    System.out.println("Menu");
    System.out.println("1. chicken ");
    System.out.println("2. meat ");
    System.out.println("3. vegetables ");
    System.out.println("5. Exit");
    System.out.print("Enter your choice: ");
    choice = sc.nextInt();
    switch (choice) {
        case 1:
            System.out.println("1. chicken ");
            break;
        case 2:
            System.out.println("2. meat ");
            break;
    case 3:
            System.out.println("3. vegetables ");
            break;
            case 4:
                System.out.println("4. Exit");
                break;

    }
}
            while(choice!=4);


    }
}

