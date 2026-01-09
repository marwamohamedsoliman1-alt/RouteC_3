package dayTwo;

import java.util.Scanner;

public class conditionalStatment {
    public static void main(String[] args) {

    Scanner scanner = new Scanner(System.in);
//        System.out.print("Enter  num1: ");
//    int num1 = scanner.nextInt();
//        System.out.print("Enter  num2: ");
//    int num2 = scanner.nextInt();
//        System.out.print("Enter  num3: ");
//    int num3 = scanner.nextInt();
//
//     if (num1>num2 && num1>num3)
//            System.out.print("num1 is the largest number" );
//            else if(num2>num1&& num2>num3)
//            System.out.print("num2 is the largest number" );
//    else
//        System.out.print("num3 is the largest number" );

//    if(dayNumber==1)
//        System.out.print("today is saturday");
//    else if(dayNumber==2)
//        System.out.print("today is sunday");
//    else if(dayNumber==3)
//        System.out.print("today  is monday");
//    else if(dayNumber==4)
//        System.out.print("today  is tuesday" );
//    else if(dayNumber==5)
//        System.out.print("today  is wednesday");
//    else if (dayNumber == 6)
//        System.out.print("today is thursday");
//    else
     //   System.out.print("today is friday");
        String dayNumber = scanner.nextLine();

switch(dayNumber){
    case "Saturday":
        System.out.print("today is saturday");
        break;
        case   "Sunday":
            System.out.print("today is sunday");
            break;
            case "Monday":
                System.out.print("today is monday");
                break;
                case  "Tuesday":
                    System.out.print("today is tuesday");
                    break;
                    case  "Wednesday":
                        System.out.print("today is wednesday");
                        break;
                        case  "Thursday":
                            System.out.print("today is thursday");
                            break;
                            case  "Friday":
                                System.out.print("today is friday");
                                break;

    default:
            System.out.println("invalid day number");
}


    }


}