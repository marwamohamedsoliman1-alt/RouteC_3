package dayTwo;

import java.util.Scanner;

public class employeeGrossSalary {
    public  static void main() {
        int rate=15;
        int maxWeeklyHours=45;
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number of weekly hours ");
        int employeeWeelyHours=sc.nextInt();
        while (employeeWeelyHours>maxWeeklyHours ||employeeWeelyHours<=0) {
            System.out.println("enter a number between 1 and 45");
            System.out.println("enter your weekly hours ");
            employeeWeelyHours=sc.nextInt();

        }

            System.out.println(employeeWeelyHours*rate);




    }


}

