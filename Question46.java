/*Use logical operators to determine whether a student passes.

Condition:

Marks >= 40
Attendance >= 75%*/
 /*import java.util.Scanner;

public class Question46 {

    public static void passFail() {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter your marks:");
        int marks = input.nextInt();
        System.out.println("Enter your attendance:");
        int attendance=input.nextInt();
        if(marks>=40 && attendance>=75){
            System.out.println("Pass");

        }
        else{
            System.out.println("Fail");
        }
        input.close();

    }
}*/
public class Question46 {

    public static void passFail() {
        int marks = 50, attendance = 85;
        if (marks >= 45 && attendance >= 75) {
            System.out.println("Pass");
        } else {
            System.out.println("Fail");
        }
    }
}
