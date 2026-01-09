package dayTwo;

import java.util.Scanner;

public class Roomarea {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter length :");
        double length = sc.nextDouble();
        System.out.println("Enter width :");
        double width = sc.nextDouble();
        double area = length * width;
        calsum(5,6);
        }
        public static int calsum(int firstname,int secondname) {
            int result = firstname + secondname;
            System.out.println(result);

            return result;
        }
        }


