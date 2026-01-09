package dayTwo;

import java.util.Scanner;

public class studentAverageScore {
    public  static void main() {

        double total=0;
 int numberOfStudents = 3;
 int numberOfCourses = 4;
 Scanner sc = new Scanner(System.in);
 for(int i=1;i<=numberOfStudents;i++) {
     for (int j = 1; j <= numberOfCourses; j++) {
         System.out.println("Enter score of course " + (j) + "for student " + (i));

         double score = sc.nextDouble();
         total = total + score;
     }

     double average = total / numberOfCourses;
     System.out.println("the average score of student " + (i) + "is" + average);
 }
    }
}
